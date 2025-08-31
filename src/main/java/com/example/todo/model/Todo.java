package com.example.todo.model;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="todo")
@Data
public class Todo {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String task;

  private Boolean completed;
}
