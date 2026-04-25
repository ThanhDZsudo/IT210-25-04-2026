package demo.personaltodo.service.impl;

import demo.personaltodo.dto.TodoDto;
import demo.personaltodo.model.Todo;
import demo.personaltodo.repository.TodoRepo;
import demo.personaltodo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {
    private final TodoRepo todoRepo;

    @Override
    public List<Todo> findAll() {
        return todoRepo.findAll();
    }

    @Override
    public Todo save(TodoDto todo) {
         Todo newTodo = new Todo();
         newTodo.setTitle(todo.getTitle());
         newTodo.setDueDate(todo.getDueDate());
         newTodo.setStatus(todo.getStatus());
         newTodo.setPriority(todo.getPriority());
         return todoRepo.save(newTodo);
    }
}
