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
import ru.driagin.studentsecurity.entity.StudyGroup;
import ru.driagin.studentsecurity.repository.StudyGroupRepository;

@Controller
@RequiredArgsConstructor
public class StudyGroupController {

    private static final String FORM_VIEW = "add-group-form";

    private final StudyGroupRepository groups;

    @GetMapping("/groups")
    public String list(Model model) {
        model.addAttribute("groups", groups.findAll(Sort.by("name", "id")));
        return "list-groups";
    }

    @GetMapping("/addGroupForm")
    public String addForm(Model model) {
        model.addAttribute("group", new GroupForm(null, "", "", null));
        return FORM_VIEW;
    }

    @GetMapping("/showGroupUpdateForm")
    public String updateForm(@RequestParam int groupId, Model model) {
        StudyGroup group = requireGroup(groupId);
        model.addAttribute("group", new GroupForm(group.getId(), group.getName(),
                group.getFaculty(), group.getCourse()));
        return FORM_VIEW;
    }

    @Transactional
    @PostMapping("/saveGroup")
    public String save(@Valid @ModelAttribute("group") GroupForm form, BindingResult result,
                       RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return FORM_VIEW;
        }
        if (form.id() == null) {
            groups.save(new StudyGroup(form.name(), form.faculty(), form.course()));
            redirect.addFlashAttribute("message", "Группа добавлена.");
        } else {
            requireGroup(form.id()).update(form.name(), form.faculty(), form.course());
            redirect.addFlashAttribute("message", "Данные группы обновлены.");
        }
        return "redirect:/groups";
    }

    @Transactional
    @PostMapping("/deleteGroup")
    public String delete(@RequestParam int groupId, RedirectAttributes redirect) {
        groups.delete(requireGroup(groupId));
        redirect.addFlashAttribute("message", "Группа удалена.");
        return "redirect:/groups";
    }

    private StudyGroup requireGroup(int id) {
        return groups.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Группа не найдена"));
    }

    public record GroupForm(
            @Positive Integer id,
            @NotBlank @Size(max = 30) String name,
            @NotBlank @Size(max = 20) String faculty,
            @NotNull @Positive @Max(6) Integer course
    ) {
    }
}
