package com.todo.todoapp.service.impl;

import com.todo.todoapp.dto.TodoDTO;
import com.todo.todoapp.entity.TodoEntity;
import com.todo.todoapp.mappers.TodoMappers;
import com.todo.todoapp.repository.TodoRepository;
import com.todo.todoapp.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {

    private TodoRepository repository;

    public TodoServiceImpl(TodoRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @Override
    public TodoDTO addTodo(TodoDTO todo) {
        TodoEntity todoEntity = TodoMappers.dtoToEntity(todo);
        //enforce default
        todoEntity.setCompleted(false);

        TodoEntity added = repository.save(todoEntity);
        return TodoMappers.entityToDto(added);
    }

    // READ ONE
    @Override
    public TodoDTO getById(Long id) {
        TodoEntity todo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        return TodoMappers.entityToDto(todo);
    }

    // READ ALL
    @Override
    public List<TodoDTO> getAllTodos() {
        List<TodoEntity> list = repository.findAll();

        List<TodoDTO> dtoList = new ArrayList<>();

        for (TodoEntity val : list) {
            TodoDTO dto = TodoMappers.entityToDto(val);
            dtoList.add(dto);
        }

        return dtoList;
    }

    // UPDATE FULL (title mainly)
    @Override
    public TodoDTO updateTodo(Long id, TodoDTO dto) {
        TodoEntity existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existing.setTitle(dto.getTitle());

        TodoEntity updated = repository.save(existing);

        return TodoMappers.entityToDto(updated);
    }

    // DELETE
    @Override
    public void deleteTodo(Long id) {
        TodoEntity todo = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        try {
            repository.deleteById(id);
        } catch (Exception e) {
            e.printStackTrace(); //error
        }
    }

    // UPDATE STATUS (checkbox)
    @Override
    public TodoDTO updateStatus(Long id, boolean completed) {
        TodoEntity existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        existing.setCompleted(completed);

        TodoEntity updated = repository.save(existing);

        return TodoMappers.entityToDto(updated);
    }

    @Override
    public void deleteAllTodos() {
        repository.deleteAllTasks();
    }

}//class