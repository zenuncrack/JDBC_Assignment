package com.example.assignment.service;

import com.example.assignment.model.stats;
import com.example.assignment.model.task;
import com.example.assignment.repo.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class taskService {

    @Autowired
    private TaskRepo taskRepo;


    public String addTask(task t){
        if(taskRepo.Create(t)!=1){
            throw new RuntimeException("Task was not created");
        }
        else{
            return "Task was created";
        }
    }

    public List<task> getAllTasks() {
        if(taskRepo.getAllTasks()==null){
            throw new RuntimeException("Tasks list is null");
        }
        else {
            return taskRepo.getAllTasks();
        }
    }

    public List<task>taskById(Integer id){
        if(taskRepo.getTaskByid(id)==null){
            throw new RuntimeException("Task with id "+id+" not found");
        }
        else {
            return taskRepo.getTaskByid(id);
        }
    }

    public String updateByid(Integer id){
        try{
            taskRepo.taskCompleteByid(id);
            return "Task was updated to complete";
        }
        catch (Exception e){
            return e.getMessage();
        }
    }

    public String deletetask(Integer id){
        try {
            taskRepo.deletetask(id);
            return "Task was deleted";
        }
        catch (Exception e){
            return e.getMessage();
        }
    }

    public List<task>highest_prior(){
        try {
            return taskRepo.highest_prior();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public stats getStats(){

        return taskRepo.getStats();
    }
}
