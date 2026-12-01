package ru.driagin.studentsecurity.dto;

import java.util.List;

public record UserSummary(String firstName, String lastName, String email, List<String> roles) {
}
