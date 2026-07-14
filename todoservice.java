package com.example.todo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class todoservice {
    @Autowired
    private todorepository repository;
    //get all task
    public List<todo>getAllTask(){
        return repository.findAll();
    }
    //get task by id
    public todo getTaskById(Long id){
        return repository.findById(id).orElse(null);
    }
    //add task
    public todo saveTask(todo todo){
        return repository.save(todo);
    }
    //update task
    public todo updateTask(Long id, todo todo){
        todo existing = repository.findById(id).orElse(null);
        if(existing!=null){
            existing.setTask(todo.getTask());
            existing.setCompleted(todo.isCompleted());
            return repository.save(existing);
        }
        return null;
    }
    //delete task
    public void deleteTask(Long id){
        repository.deleteById(id);
    }
}
