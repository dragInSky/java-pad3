package ru.driagin.studentdb.controller;

import jakarta.validation.Valid;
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
import ru.driagin.studentdb.entity.Discipline;
import ru.driagin.studentdb.service.DisciplineService;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
@RequiredArgsConstructor
public class DisciplineController {

    private final DisciplineService service;

    @GetMapping
    public ApiResponse<List<Discipline>> findAll() {
        return ApiResponse.ok(service.findAll());
    }

    @GetMapping("/{id}")
    public ApiResponse<Discipline> findById(@PathVariable int id) {
        return ApiResponse.ok(service.findById(id));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Discipline>> create(@Valid @RequestBody DisciplineInput input) {
        if (input.id() != null) {
            throw new IllegalArgumentException("При создании id назначается автоматически");
        }
        Discipline discipline = service.create(input.name(), input.hours());
        return ResponseEntity.created(URI.create("/api/disciplines/" + discipline.getId()))
                .body(ApiResponse.ok(discipline));
    }

    @PutMapping
    public ApiResponse<Discipline> update(@Valid @RequestBody DisciplineInput input) {
        if (input.id() == null) {
            throw new IllegalArgumentException("При обновлении требуется id");
        }
        return ApiResponse.ok(service.update(input.id(), input.name(), input.hours()));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable int id) {
        service.delete(id);
        return ApiResponse.deleted();
    }

    public record DisciplineInput(
            @Positive Integer id,
            @NotBlank @Size(max = 80) String name,
            @NotNull @Positive Integer hours
    ) {
    }
}
