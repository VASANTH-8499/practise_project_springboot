
package com.example.practise_project;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/workers")
@CrossOrigin(origins = "http://localhost:3000") // allow frontend React
public class WorkerController {

    private final WorkerRepository repo;

    public WorkerController(WorkerRepository repo) {
        this.repo = repo;
    }

    // Save Worker
    @PostMapping
    public Worker createWorker(@RequestBody Worker worker) {
        return repo.save(worker);
    }

    // Get All Workers
    @GetMapping
    public List<Worker> getWorkers() {
        return repo.findAll();
    }
}
