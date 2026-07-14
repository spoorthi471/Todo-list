package com.example.todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class todocontroller {
    @Autowired
    private todoservice service;
    //get all task
    @GetMapping
    public List<todo> getAllTask(){
        return service.getAllTask();
    }
    //get task by id
    @GetMapping("/{id}")
    public todo getTaskById(@PathVariable Long id){
        return service.getTaskById(id);
    }
    //add task
    @PostMapping("/new")
    public todo saveTask(@RequestBody todo todo){
        return service.saveTask(todo);
    }
    //update task
    @PutMapping("/update/{id}")
    public todo updateTask(@PathVariable Long id,@RequestBody todo todo){
        return service.updateTask(id,todo);
    }
    //delete task
    @DeleteMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id){
        service.deleteTask(id);
        return "Task Deleted Successfully!";
    }
}
