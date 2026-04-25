package com.java.solid_principle.repository;

import com.java.solid_principle.model.Do.TodoListDO;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Repository
public class TodoListRepositoryImpl implements TodoListRepository {

    private List<TodoListDO> activeList;

    private List<TodoListDO> completedList;

    @Override
    public List<TodoListDO> getAllActiveTask() {
        return activeList;
    }

    @Override
    public TodoListDO addTask(TodoListDO todoListDO) {
        activeList.add(todoListDO);
        return todoListDO;
    }

    @PostConstruct
    void init() {
        /**
         * Less Memory Overhead, Store less value
         */
        activeList = new ArrayList<>();
        activeList.add(generateRandomTodo());

        /**
         * Higher Memory Overhead, store pointer to the prev and next value
         */
        completedList = new LinkedList<>();
        completedList.add(generateRandomTodo());
    }

    private TodoListDO generateRandomTodo() {
        return new TodoListDO("try", "test");
    }
}
