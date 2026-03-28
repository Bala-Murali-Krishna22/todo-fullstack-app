package com.todo.todoapp.mappers;

import com.todo.todoapp.dto.TodoDTO;
import com.todo.todoapp.entity.TodoEntity;

public class TodoMappers {

    public static TodoEntity dtoToEntity(TodoDTO dto){
        TodoEntity entity = new TodoEntity();

        //entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        //entity.setCompleted(dto.isCompleted());

        return entity;
    }//1

    public static TodoDTO entityToDto(TodoEntity entity){
        TodoDTO dto = new TodoDTO();

        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setCompleted(entity.isCompleted());

        return dto;
    }//2

}//class