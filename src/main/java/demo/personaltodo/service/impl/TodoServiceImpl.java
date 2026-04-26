package demo.personaltodo.service.impl;

import demo.personaltodo.dto.TodoDto;
import demo.personaltodo.model.Todo;
import demo.personaltodo.repository.TodoRepo;
import demo.personaltodo.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoServiceImpl implements TodoService {
    private final TodoRepo todoRepo;

    @Override
    public List<Todo> findAll() {
        return todoRepo.findAll();
    }

    @Override
    public Todo save(TodoDto todoDto) {
        Todo entity;
        // Kiểm tra xem là thao tác Update hay Thêm mới
        if (todoDto.getId() != null) {
            // Update: Lấy từ DB lên để ghi đè
            entity = todoRepo.findById(todoDto.getId()).orElse(new Todo());
        } else {
            // Thêm mới: Tạo đối tượng rỗng
            entity = new Todo();
        }

        entity.setTitle(todoDto.getTitle());
        entity.setDueDate(todoDto.getDueDate());
        entity.setStatus(todoDto.getStatus());
        entity.setPriority(todoDto.getPriority());

        return todoRepo.save(entity);
    }

    @Override
    public TodoDto findById(Long id) {
        Optional<Todo> todoOpt = todoRepo.findById(id);
        if (todoOpt.isPresent()) {
            Todo todo = todoOpt.get();
            TodoDto dto = new TodoDto();
            dto.setId(todo.getId());
            dto.setTitle(todo.getTitle());
            dto.setDueDate(todo.getDueDate());
            dto.setStatus(todo.getStatus());
            dto.setPriority(todo.getPriority());
            return dto;
        }
        return null;
    }

    @Override
    public void deleteById(Long id) {
        if (todoRepo.existsById(id)) {
            todoRepo.deleteById(id);
        }
    }
}