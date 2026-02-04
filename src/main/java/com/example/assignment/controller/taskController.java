package com.example.assignment.controller;


import com.example.assignment.model.stats;
import com.example.assignment.model.task;
import com.example.assignment.service.taskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/tasks")
public class taskController {

    @Autowired
    private taskService taskService;


    @PostMapping
    public ResponseEntity<String>addTask(@RequestBody task task){
        return ResponseEntity.ok(taskService.addTask(task));
    }

    @GetMapping
    public ResponseEntity<List<task>>getALLTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<List<task>> getTaskById(@PathVariable Integer id){
        return ResponseEntity.ok(taskService.taskById(id));
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<String>addTask(@PathVariable Integer id){
        return ResponseEntity.ok(taskService.updateByid(id));
    }

    @DeleteMapping("/{id}/Delete")
    public ResponseEntity<String> deleteTask(@PathVariable Integer id){
        return ResponseEntity.ok(taskService.deletetask(id));
    }

    @GetMapping("/highest_priority")
    public ResponseEntity<List<task>> getHighestPriorityTask(){
        return ResponseEntity.ok(taskService.highest_prior());
    }
    @GetMapping("/stats")
    public ResponseEntity<stats> getStats(){
        return ResponseEntity.ok(taskService.getStats());
    }

}
