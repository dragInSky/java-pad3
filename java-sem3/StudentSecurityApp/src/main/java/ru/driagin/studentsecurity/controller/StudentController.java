package ru.driagin.studentsecurity.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.driagin.studentsecurity.entity.Student;
import ru.driagin.studentsecurity.repository.StudentRepository;

@Controller
@RequiredArgsConstructor
public class StudentController {

    private static final String FORM_VIEW = "add-student-form";

    private final StudentRepository students;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("students", students.findAll(Sort.by("surname", "name", "id")));
        return "list-students";
    }

    @GetMapping("/addStudentForm")
    public String addForm(Model model) {
        model.addAttribute("student", new StudentForm(null, "", "", "", null));
        return FORM_VIEW;
    }

    @GetMapping("/showUpdateForm")
    public String updateForm(@RequestParam int studentId, Model model) {
        Student student = requireStudent(studentId);
        model.addAttribute("student", new StudentForm(student.getId(), student.getName(),
                student.getSurname(), student.getFaculty(), student.getAge()));
        return FORM_VIEW;
    }

    @Transactional
    @PostMapping("/saveStudent")
    public String save(@Valid @ModelAttribute("student") StudentForm form, BindingResult result,
                       RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return FORM_VIEW;
        }
        if (form.id() == null) {
            students.save(new Student(form.name(), form.surname(), form.faculty(), form.age()));
            redirect.addFlashAttribute("message", "Студент добавлен.");
        } else {
            requireStudent(form.id()).update(form.name(), form.surname(), form.faculty(), form.age());
            redirect.addFlashAttribute("message", "Данные студента обновлены.");
        }
        return "redirect:/list";
    }

    @Transactional
    @PostMapping("/deleteStudent")
    public String delete(@RequestParam int studentId, RedirectAttributes redirect) {
        students.delete(requireStudent(studentId));
        redirect.addFlashAttribute("message", "Студент удалён.");
        return "redirect:/list";
    }

    private Student requireStudent(int id) {
        return students.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Студент не найден"));
    }

    public record StudentForm(
            @Positive Integer id,
            @NotBlank @Size(max = 15) String name,
            @NotBlank @Size(max = 25) String surname,
            @NotBlank @Size(max = 20) String faculty,
            @NotNull @Positive @Max(150) Integer age
    ) {
    }
}
