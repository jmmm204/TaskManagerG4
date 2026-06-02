package com.example.taskmanager.service;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.repository.RepositoryTask;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.UUID;

// Inversion de control: Forma que toma SpringBoot para las Clases
@Service
public class ServiceTask {

    private final RepositoryTask repositoryTask;

    public ServiceTask(RepositoryTask repositoryTask) {
        this.repositoryTask = repositoryTask;
    }

    public List<Task> findAll(){
        return repositoryTask.findAll();
    }

    public Task save(Task task){
        return repositoryTask.save(task);
    }

    public Task findById(UUID id){
        return repositoryTask.findById(id).orElseThrow(
                ()-> new RuntimeException("No se encuentra la entidad con el ID: " + id)
        );
    }

}