package ru.driagin.studentdb.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.driagin.studentdb.entity.Student;
import ru.driagin.studentdb.service.StudentService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @GetMapping
    public ApiResponse<List<Student>> findAll() {
        return ApiResponse.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Student> findById(@PathVariable int id) {
        return ApiResponse.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> create(@Valid @RequestBody StudentInput input) {
        if (input.id() != null) {
            throw new IllegalArgumentException("При создании id назначается автоматически");
        }
        Student student = service.create(input.name(), input.surname(), input.faculty(), input.age());
        return ResponseEntity.created(URI.create("/api/students/" + student.getId()))
                .body(ApiResponse.ok(student));
    }

    @PutMapping
    public ApiResponse<Student> update(@Valid @RequestBody StudentInput input) {
        if (input.id() == null) {
            throw new IllegalArgumentException("При обновлении требуется id");
        }
        return ApiResponse.ok(service.update(input.id(), input.name(), input.surname(),
                input.faculty(), input.age()));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable int id) {
        service.delete(id);
        return ApiResponse.deleted();
    }

    public record StudentInput(
            @Positive Integer id,
            @NotBlank @Size(max = 15) String name,
            @NotBlank @Size(max = 25) String surname,
            @NotBlank @Size(max = 20) String faculty,
            @NotNull @Positive @Max(150) Integer age
    ) {
    }
}
