package com.todo.todoapp.controller;

import com.todo.todoapp.dto.TodoDTO;
import com.todo.todoapp.service.TodoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/todos")
public class TodoController {

    private TodoService service;

    public TodoController(TodoService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    public TodoDTO addTodo(@RequestBody TodoDTO dto){
        return service.addTodo(dto);
    }

    // READ ALL
    @GetMapping
    public List<TodoDTO> getAllTodos(){
        return service.getAllTodos();
    }

    // READ ONE
    @GetMapping("/{id}")
    public TodoDTO getById(@PathVariable Long id){
        return service.getById(id);
    }

    // UPDATE (title)
    @PutMapping("/{id}")
    public TodoDTO updateTodo(@PathVariable("id") Long id,
                              @RequestBody TodoDTO dto){
        return service.updateTodo(id, dto);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteTodo(@PathVariable("id") Long id){
        service.deleteTodo(id);
    }

    // UPDATE STATUS (checkbox)
    @PutMapping("/{id}/status")
    public TodoDTO updateStatus(@PathVariable("id") Long id,
                                @RequestParam("completed") boolean completed){
        return service.updateStatus(id, completed);
    }

    @DeleteMapping("/all")
    public void deleteAllTodos(){
        service.deleteAllTodos();
    }

}//class