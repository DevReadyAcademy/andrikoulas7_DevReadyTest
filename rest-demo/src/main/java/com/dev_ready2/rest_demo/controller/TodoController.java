package com.dev_ready2.rest_demo.controller;

import com.dev_ready2.rest_demo.model.TodoItem;
import com.dev_ready2.rest_demo.repo.TodoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/todo")
public class TodoController {

    @Autowired
    private TodoRepo todoRepo;

    @GetMapping
    public List<TodoItem> findAll() {
        return todoRepo.findAll();
    }

    @PostMapping
    public ResponseEntity<TodoItem> createProduct(@RequestBody TodoItem product) {
        TodoItem todoItem1 = todoRepo.save(product);
        return ResponseEntity.ok(todoItem1);
    }

    @PutMapping
    public TodoItem update(@RequestBody TodoItem todoItem) {
        return todoRepo.save(todoItem);
    }

    @DeleteMapping(value = "/{id}")
    public void delete(@PathVariable Long id) {
        todoRepo.deleteById(id);
    }
    //Test

}
