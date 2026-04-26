package demo.personaltodo.controller;

import demo.personaltodo.dto.TodoDto;
import demo.personaltodo.model.Priority;
import demo.personaltodo.model.Status;
import demo.personaltodo.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/")
public class TodoController {
    private final TodoService todoService;

    @GetMapping
    public String home(Model model) {
        model.addAttribute("todos", todoService.findAll());
        if (!model.containsAttribute("todo")) {
            model.addAttribute("todo", new TodoDto());
        }
        model.addAttribute("statuses", Status.values());
        model.addAttribute("priorities", Priority.values());
        return "list";
    }

    @PostMapping("/save")
    public String saveTodo(@Valid @ModelAttribute("todo") TodoDto todo,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {
        if(bindingResult.hasErrors()) {
            model.addAttribute("todos", todoService.findAll());
            model.addAttribute("statuses", Status.values());
            model.addAttribute("priorities", Priority.values());
            return "list";
        }

        todoService.save(todo);

        String msg = (todo.getId() != null) ? "Cập nhật công việc thành công!" : "Thêm mới công việc thành công!";
        redirectAttributes.addFlashAttribute("message", msg);

        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editTodo(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        TodoDto todoDto = todoService.findById(id);
        if (todoDto == null) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không tìm thấy công việc!");
            return "redirect:/";
        }

        model.addAttribute("todo", todoDto);
        model.addAttribute("todos", todoService.findAll());
        model.addAttribute("statuses", Status.values());
        model.addAttribute("priorities", Priority.values());

        return "list";
    }

    @GetMapping("/delete/{id}")
    public String deleteTodo(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            todoService.deleteById(id);
            redirectAttributes.addFlashAttribute("message", "Đã xóa công việc thành công!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("errorMessage", "Lỗi khi xóa công việc!");
        }
        return "redirect:/";
    }
}