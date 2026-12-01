package ru.driagin.studentsecurity.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.driagin.studentsecurity.dto.RegistrationForm;
import ru.driagin.studentsecurity.dto.UserSummary;
import ru.driagin.studentsecurity.entity.Role;
import ru.driagin.studentsecurity.entity.User;
import ru.driagin.studentsecurity.repository.RoleRepository;
import ru.driagin.studentsecurity.repository.UserRepository;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder passwordEncoder;

    public boolean emailExists(String email) {
        return users.existsByEmail(normalizeEmail(email));
    }

    @Transactional
    public void register(RegistrationForm form) {
        Role role = roles.findByName(Role.USER).orElseThrow();
        save(form, role);
    }

    @Transactional(readOnly = true)
    public List<UserSummary> findAll() {
        return users.findAllByOrderByLastNameAscFirstNameAscIdAsc().stream()
                .map(user -> new UserSummary(user.getFirstName(), user.getLastName(), user.getEmail(),
                        user.getRoles().stream().map(Role::getName).sorted().toList()))
                .toList();
    }

    @Transactional
    public void initializeAccounts(RegistrationForm administrator) {
        findOrCreateRole(Role.USER);
        Role adminRole = findOrCreateRole(Role.ADMIN);
        if (administrator == null) {
            return;
        }

        String email = normalizeEmail(administrator.getEmail());
        users.findByEmail(email).ifPresentOrElse(existing -> {
            boolean alreadyAdmin = existing.getRoles().stream()
                    .anyMatch(role -> Role.ADMIN.equals(role.getName()));
            if (!alreadyAdmin) {
                throw new IllegalStateException("Адрес администратора уже занят обычной учётной записью");
            }
        }, () -> save(administrator, adminRole));
    }

    private Role findOrCreateRole(String name) {
        return roles.findByName(name).orElseGet(() -> roles.save(new Role(name)));
    }

    private void save(RegistrationForm form, Role role) {
        users.save(new User(form.getFirstName().strip(), form.getLastName().strip(),
                normalizeEmail(form.getEmail()), passwordEncoder.encode(form.getPassword()), role));
    }

    static String normalizeEmail(String email) {
        return email.strip().toLowerCase(Locale.ROOT);
    }
}
