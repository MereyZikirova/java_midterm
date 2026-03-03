package kz.iitu.hello;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public String list(@RequestParam(required = false) Long id, Model model){
        model.addAttribute("users", userRepository.findAll());

        User form = (id == null)
                ? new User()
                : userRepository.findById(id).orElseGet(User::new);

        model.addAttribute("form", form);
        model.addAttribute("editMode", id != null);

        return "users";
    }

    @PostMapping("/users")
    public String create(User user, Model model) {
        userRepository.save(user);
        return "redirect:/users";
    }

    @PutMapping("/users/{id}")
    public String update(@PathVariable(name="id") Long id, User userForm, Model model) {
        User userModel = userRepository.getById(id);
        userModel.setName(userForm.getName());
        userRepository.save(userModel);
        return "redirect:/users";
    }

    @DeleteMapping("/users/{id}")
    public String delete(@PathVariable(name="id") Long id, Model model) {
        userRepository.deleteById(id);
        return "redirect:/users";
    }


}
