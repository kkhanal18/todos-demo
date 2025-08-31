package com.example.todo.controller;

import com.example.todo.model.Todo;
import com.example.todo.repository.TodoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/todos")
public class TodoController {

  @Autowired
  private TodoRepository todoRepository;

  @GetMapping
  public List<Todo> getAllTodoItems() {
    return todoRepository.findAll();
  }

  @GetMapping("/{id}")
  public ResponseEntity<Todo> getTodoItemById(@PathVariable Long id) {
    Optional<Todo> todoItem = todoRepository.findById(id);
    return todoItem.map(ResponseEntity::ok)
      .orElseGet(() -> ResponseEntity.notFound().build());
  }

  @PostMapping
  public Todo createTodoItem(@RequestBody Todo todoItem) {
    return todoRepository.save(todoItem);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Todo> updateTodoItem(@PathVariable Long id, @RequestBody Todo todoDetails) {
    Optional<Todo> optionalTodoItem = todoRepository.findById(id);

    if (optionalTodoItem.isPresent()) {
      Todo todoItem = optionalTodoItem.get();
      todoItem.setTask(todoDetails.getTask());
      todoItem.setCompleted(todoDetails.getCompleted());

      Todo updatedTodoItem = todoRepository.save(todoItem);
      return ResponseEntity.ok(updatedTodoItem);
    } else {
      return ResponseEntity.notFound().build();
    }
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> deleteTodoItem(@PathVariable Long id) {
    if (todoRepository.existsById(id)) {
      todoRepository.deleteById(id);
      return ResponseEntity.noContent().build();
    } else {
      return ResponseEntity.notFound().build();
    }
  }

}
