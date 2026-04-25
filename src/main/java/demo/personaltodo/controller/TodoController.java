package demo.personaltodo.controller;

import demo.personaltodo.dto.TodoDto;
import demo.personaltodo.model.Priority;
import demo.personaltodo.model.Status;
import demo.personaltodo.model.Todo;
import demo.personaltodo.service.TodoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequiredArgsConstructor
@RequestMapping
public class TodoController {
    private final TodoService todoService;
    @GetMapping
    public String home(Model model) {
        model.addAttribute("todos", todoService.findAll());
        model.addAttribute("todo", new TodoDto());
        model.addAttribute("statuses", Status.values());
        model.addAttribute("priorities", Priority.values());
        return "list";
    }

    @PostMapping("/save")
    public String saveTodo(@Valid @ModelAttribute("todo") TodoDto todo, BindingResult bindingResult, Model model) {
        if(bindingResult.hasErrors()) {
            model.addAttribute("todos", todoService.findAll());
            model.addAttribute("statuses", Status.values());
            model.addAttribute("priorities", Priority.values());
            return "list";
        }
        todoService.save(todo);
        return "redirect:/";
    }
}
