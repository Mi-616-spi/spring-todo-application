
package com.example.todo.Controller;

import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.service.TodoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/todo")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping("/posttodo")
    public ResponseEntity<TodoModel> postTodo(
            @Valid @RequestBody TodoRequest request) {

        TodoModel todo = todoService.postTodo(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(todo);
    }


    @GetMapping("/getalltodo")
    public ResponseEntity<List<TodoModel>> getAllTodo(){
        return ResponseEntity.ok(
            todoService.getAllTodo());
    }

    @GetMapping("/gettodobyid/{id}")
    public ResponseEntity<TodoModel> getTodoModel(@PathVariable long id){
        return ResponseEntity.ok(todoService.getTodoModel(id));
    }

    @PutMapping("/updatetodo/{id}")
    public ResponseEntity<TodoModel> updateTodo(@PathVariable long id, @RequestBody TodoRequest request){
        return ResponseEntity.ok(todoService.updateTodo(id, request));
    }

    @DeleteMapping("/deletetodo/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable long id){
        todoService.deleteTodo(id);
        return ResponseEntity.noContent().build();
    }
}
