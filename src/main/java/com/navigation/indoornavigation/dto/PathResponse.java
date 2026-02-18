package com.navigation.indoornavigation.dto;

import com.navigation.indoornavigation.entity.Node;
import java.util.List;

/**
 * DTO for returning shortest path result
 * Contains the path (list of nodes) and total distance
 */
public class PathResponse {

    private List<Node> path;
    private double totalDistance;

    public PathResponse() {}

    public PathResponse(List<Node> path, double totalDistance) {
        this.path = path;
        this.totalDistance = totalDistance;
    }

    public List<Node> getPath() {
        return path;
    }

    public void setPath(List<Node> path) {
        this.path = path;
    }

    public double getTotalDistance() {
        return totalDistance;
    }

    public void setTotalDistance(double totalDistance) {
        this.totalDistance = totalDistance;
    }

    @Override
    public String toString() {
        return "PathResponse{" +
                "path=" + path +
                ", totalDistance=" + totalDistance +
                '}';
    }
}
