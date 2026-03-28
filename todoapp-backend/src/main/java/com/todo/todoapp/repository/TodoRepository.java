package com.todo.todoapp.repository;

import com.todo.todoapp.entity.TodoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

public interface TodoRepository extends JpaRepository<TodoEntity, Long> {

    @Modifying
    @Transactional
    @Query("DELETE FROM TodoEntity")
    void deleteAllTasks(); // custom method

}
