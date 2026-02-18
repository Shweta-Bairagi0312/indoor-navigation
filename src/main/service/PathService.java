package com.navigation.indoornavigation.service;

import com.navigation.indoornavigation.entity.Edge;
import com.navigation.indoornavigation.entity.Node;
import com.navigation.indoornavigation.repository.EdgeRepository;
import com.navigation.indoornavigation.repository.NodeRepository;
import com.navigation.indoornavigation.dto.PathResponse;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PathService {

    private final NodeRepository nodeRepository;
    private final EdgeRepository edgeRepository;

    public PathService(NodeRepository nodeRepository, EdgeRepository edgeRepository) {
        this.nodeRepository = nodeRepository;
        this.edgeRepository = edgeRepository;
    }

    public PathResponse findShortestPath(Long startId, Long endId) {

        List<Node> nodes = nodeRepository.findAll();
        List<Edge> edges = edgeRepository.findAll();

        // Build adjacency list
        Map<Long, List<Edge>> graph = new HashMap<>();

        for (Edge edge : edges) {

            // Add source → destination
            graph.computeIfAbsent(edge.getSource().getId(), k -> new ArrayList<>()).add(edge);

            // Add destination → source (UNDIRECTED GRAPH)
            Edge reverseEdge = new Edge(
                    edge.getDestination(),
                    edge.getSource(),
                    edge.getWeight()
            );

            graph.computeIfAbsent(edge.getDestination().getId(), k -> new ArrayList<>()).add(reverseEdge);
        }

        // Dijkstra setup
        Map<Long, Double> distances = new HashMap<>();
        Map<Long, Long> previous = new HashMap<>();
        PriorityQueue<Long> pq = new PriorityQueue<>(Comparator.comparingDouble(distances::get));

        for (Node node : nodes) {
            distances.put(node.getId(), Double.MAX_VALUE);
        }

        distances.put(startId, 0.0);
        pq.add(startId);

        while (!pq.isEmpty()) {

            Long current = pq.poll();

            if (!graph.containsKey(current)) continue;

            for (Edge edge : graph.get(current)) {

                Long neighbor = edge.getDestination().getId();
                double newDist = distances.get(current) + edge.getWeight();

                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    previous.put(neighbor, current);
                    pq.add(neighbor);
                }
            }
        }

        // Reconstruct path
        List<Node> path = new ArrayList<>();
        Long step = endId;

        while (step != null) {
            Node node = nodeRepository.findById(step).orElse(null);
            path.add(node);
            step = previous.get(step);
        }

        Collections.reverse(path);

        return new PathResponse(path, distances.get(endId));
    }
}
