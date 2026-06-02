package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.ServiceTask;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/task")
public class ControllerTask {

    private final ServiceTask service;

    public ControllerTask(ServiceTask service) {
        this.service = service;
    }

    // Response Entity retorna la respuesta pero con codigo http
    @GetMapping("/all")
    public ResponseEntity<List<Task>> getAll(){
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/task/{id}")
    public ResponseEntity<Task> findById(@PathVariable UUID id){
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping("/save")
    public ResponseEntity<Task> save(@RequestBody Task task){
        return ResponseEntity.ok(service.save(task));
    }
}