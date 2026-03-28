package com.todo.todoapp.service;

import com.todo.todoapp.dto.TodoDTO;

import java.util.List;

public interface TodoService {

    // CREATE
    TodoDTO addTodo(TodoDTO todo);

    // READ
    TodoDTO getById(Long id);
    List<TodoDTO> getAllTodos();

    // UPDATE
    TodoDTO updateTodo(Long id, TodoDTO todo);

    // DELETE
    void deleteTodo(Long id);

    // SPECIAL (Toggle completed)
    TodoDTO updateStatus(Long id, boolean completed);

    //Delete ALL
    void deleteAllTodos();
}