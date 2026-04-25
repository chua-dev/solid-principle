package com.java.solid_principle.service;

import com.java.solid_principle.object.request.AddTodoRequest;

public interface TodoListService {

    AddTodoRequest newTask(AddTodoRequest todo);

    String completeTask(String taskName);
}
