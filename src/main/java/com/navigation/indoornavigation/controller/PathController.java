// package com.navigation.indoornavigation.controller;

// import org.springframework.web.bind.annotation.*;
// import java.util.List;
// import com.navigation.indoornavigation.entity.Path;
// import com.navigation.indoornavigation.service.PathService;

// @RestController
// @RequestMapping("/api/paths")
// @CrossOrigin
// public class PathController {

//     private final PathService service;

//     public PathController(PathService service) {
//         this.service = service;
//     }

//     @PostMapping
//     public Path save(@RequestBody Path path) {
//         return service.save(path);
//     }

//     @GetMapping
//     public List<Path> getAll() {
//         return service.getAll();
//     }

//     @GetMapping("/{id}")
//     public Path getById(@PathVariable Long id) {
//         return service.getById(id);
//     }
// }



package com.navigation.indoornavigation.controller;

import com.navigation.indoornavigation.entity.Path;
import com.navigation.indoornavigation.service.PathService;
import com.navigation.indoornavigation.dto.PathResponse;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/paths")
@CrossOrigin
public class PathController {

    private final PathService pathService;

    public PathController(PathService pathService) {
        this.pathService = pathService;
    }

    // =========================
    // CRUD operations for Path
    // =========================

    @PostMapping
    public Path save(@RequestBody Path path) {
        return pathService.save(path);
    }

    @GetMapping
    public List<Path> getAll() {
        return pathService.getAll();
    }

    @GetMapping("/{id}")
    public Path getById(@PathVariable Long id) {
        return pathService.getById(id);
    }

    // =========================
    // Shortest path calculation
    // =========================

    /**
     * Calculate shortest path using Dijkstra
     * Example: GET /api/paths/shortest?start=1&end=4
     */
    @GetMapping("/shortest")
    public PathResponse getShortestPath(
            @RequestParam Long start,
            @RequestParam Long end
    ) {
        return pathService.findShortestPath(start, end);
    }
}

