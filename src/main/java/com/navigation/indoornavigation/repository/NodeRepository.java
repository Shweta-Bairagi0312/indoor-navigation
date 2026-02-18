package com.navigation.indoornavigation.repository;

import com.navigation.indoornavigation.entity.Node;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NodeRepository extends JpaRepository<Node, Long> {
}
