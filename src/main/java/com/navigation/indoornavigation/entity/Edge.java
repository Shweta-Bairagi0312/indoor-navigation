package com.navigation.indoornavigation.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "edges")
public class Edge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Source Room
    @ManyToOne
    @JoinColumn(name = "source_id", nullable = false)
    private Node source;

    // Destination Room
    @ManyToOne
    @JoinColumn(name = "destination_id", nullable = false)
    private Node destination;

    private double weight;  // distance in meters

    public Edge() {}

    public Edge(Node source, Node destination, double weight) {
        this.source = source;
        this.destination = destination;
        this.weight = weight;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public Node getSource() { return source; }
    public Node getDestination() { return destination; }
    public double getWeight() { return weight; }

    public void setId(Long id) { this.id = id; }
    public void setSource(Node source) { this.source = source; }
    public void setDestination(Node destination) { this.destination = destination; }
    public void setWeight(double weight) { this.weight = weight; }
}
