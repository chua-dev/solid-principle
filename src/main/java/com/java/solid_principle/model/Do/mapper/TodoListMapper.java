package com.java.solid_principle.model.Do.mapper;

import com.java.solid_principle.model.Do.TodoListDO;
import com.java.solid_principle.object.request.AddTodoRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TodoListMapper {
    TodoListMapper INSTANCE = Mappers.getMapper(TodoListMapper.class);
    TodoListDO toDO(AddTodoRequest addTodoRequest);
    AddTodoRequest toDTO(TodoListDO todoListDO);
}
