package re.java_application_homework;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
@Controller
public class TodoController {

    @Autowired
    private TodoRepository todoRepository;

    @GetMapping("/")
    public String listTodos(Model model) {
        model.addAttribute("todos", todoRepository.findAll());
        model.addAttribute("todo", new Todo());  // For the form
        return "index";
    }

    @PostMapping("/")
    public String addTodo(@Valid @ModelAttribute Todo todo, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("todos", todoRepository.findAll());  // Re-add list for display
            return "index";  // Return to form with errors
        }
        todoRepository.save(todo);
        return "redirect:/";  // PRG pattern: Redirect to avoid duplicate submits
    }
}
