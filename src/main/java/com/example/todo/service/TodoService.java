package com.example.todo.service;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import java.util.List;

public interface TodoService {

    // Create
    TodoModel postTodo(TodoRequest request);

    // Read
    List<TodoModel> getAllTodo();

    TodoModel getTodoModel(Long id);


    // Update
    TodoModel updateTodo(Long id, TodoRequest request);

    // Delete
    void deleteTodo(Long id);
}