package ru.driagin.studentsecurity.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import ru.driagin.studentsecurity.dto.RegistrationForm;
import ru.driagin.studentsecurity.service.UserService;

@Controller
@RequiredArgsConstructor
public class AccountController {

    private final UserService users;

    @GetMapping({"/", "/index"})
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String registrationForm(Model model) {
        model.addAttribute("registration", new RegistrationForm());
        return "register";
    }

    @PostMapping("/register/save")
    public String register(@Valid @ModelAttribute("registration") RegistrationForm form, BindingResult result) {
        if (!result.hasFieldErrors("password") && !form.passwordFitsBcrypt()) {
            result.rejectValue("password", "password.tooLong", "Пароль должен занимать не больше 72 байт");
        }
        if (result.hasErrors()) {
            return "register";
        }
        if (users.emailExists(form.getEmail())) {
            return duplicateEmail(result);
        }
        try {
            users.register(form);
        } catch (DataIntegrityViolationException exception) {
            if (!users.emailExists(form.getEmail())) {
                throw exception;
            }
            return duplicateEmail(result);
        }
        return "redirect:/login?registered";
    }

    @GetMapping("/users")
    public String users(Model model) {
        model.addAttribute("users", users.findAll());
        return "users";
    }

    private String duplicateEmail(BindingResult result) {
        result.rejectValue("email", "email.duplicate", "Этот адрес уже зарегистрирован");
        return "register";
    }
}
