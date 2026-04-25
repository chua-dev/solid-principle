package com.java.solid_principle.service.impl;

import com.java.solid_principle.model.Do.TodoListDO;
import com.java.solid_principle.model.Do.mapper.TodoListMapper;
import com.java.solid_principle.object.request.AddTodoRequest;
import com.java.solid_principle.repository.TodoListRepository;
import com.java.solid_principle.service.TodoListService;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TodoListNativeImpl implements TodoListService {

    @Autowired
    private TodoListRepository todoListRepository;

    @Override
    public AddTodoRequest newTask(AddTodoRequest todo) {
        TodoListDO result = todoListRepository.addTask(convertDO(todo));
        return convertDTO(result);
    }

    @Override
    public String completeTask(String taskName) {
        return null;
    }


    private TodoListDO convertDO(AddTodoRequest addTodoRequest) {
        return TodoListDO.builder()
                .name(addTodoRequest.getName())
                .description(addTodoRequest.getDescription())
                .build();
    }

    private AddTodoRequest convertDTO(TodoListDO todoListDO) {
        return AddTodoRequest.builder()
                .name(todoListDO.getName())
                .description(todoListDO.getDescription())
                .build();
    }
}