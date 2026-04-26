package demo.personaltodo.service;

import demo.personaltodo.dto.TodoDto;
import demo.personaltodo.model.Todo;

import java.util.List;

public interface TodoService {
    List<Todo> findAll();
    Todo save(TodoDto todo);
    TodoDto findById(Long id);
    void deleteById(Long id);
}