package com.java.solid_principle.repository;

import com.java.solid_principle.model.Do.TodoListDO;

import java.util.List;

public interface TodoListRepository {
    List<TodoListDO> getAllActiveTask();

    TodoListDO addTask(TodoListDO todoListDO);
}
