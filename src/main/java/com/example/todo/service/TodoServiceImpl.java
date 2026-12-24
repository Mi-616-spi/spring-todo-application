
package com.example.todo.service;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.server.ResponseStatusException;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

import org.springframework.data.domain.Sort;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;

    
    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoModel postTodo(TodoRequest request) {
        TodoModel todo = new TodoModel();

        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null && request.completed());

        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    public TodoModel getTodoModel(Long id) {
        return todoRepository.findById(id).orElseThrow(
            () -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Data not found"
            )
        );
    }

    @Override
    public TodoModel updateTodo(Long id, TodoRequest request) {
        TodoModel todo = getTodoModel(id);

        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() != null && request.completed());

        return todoRepository.save(todo);
    }

    @Override
    public void deleteTodo(Long id) {
    TodoModel todo = getTodoModel(id);
    todoRepository.delete(todo);
    }

    @GetMapping
    public Page<TodoModel> pagination(
    @PageableDefault(page = 0,size = 5,sort = "id",
    direction = Sort.Direction.ASC) Pageable pageable) {
    return todoRepository.findAll(pageable);
    }
}
