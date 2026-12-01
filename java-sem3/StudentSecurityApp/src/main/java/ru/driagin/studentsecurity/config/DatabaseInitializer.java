package ru.driagin.studentsecurity.config;

import jakarta.validation.Validator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import ru.driagin.studentsecurity.dto.RegistrationForm;
import ru.driagin.studentsecurity.service.UserService;

@Component
public class DatabaseInitializer implements ApplicationRunner {

    private final UserService users;
    private final Validator validator;
    private final String adminEmail;
    private final String adminPassword;

    public DatabaseInitializer(UserService users, Validator validator,
                               @Value("${app.admin.email:}") String adminEmail,
                               @Value("${app.admin.password:}") String adminPassword) {
        this.users = users;
        this.validator = validator;
        this.adminEmail = adminEmail.strip();
        this.adminPassword = adminPassword;
    }

    @Override
    public void run(ApplicationArguments args) {
        if (adminEmail.isEmpty() && adminPassword.isEmpty()) {
            users.initializeAccounts(null);
            return;
        }

        RegistrationForm administrator = new RegistrationForm();
        administrator.setFirstName("Администратор");
        administrator.setLastName("Системы");
        administrator.setEmail(adminEmail);
        administrator.setPassword(adminPassword);
        if (!validator.validate(administrator).isEmpty() || !administrator.passwordFitsBcrypt()) {
            throw new IllegalStateException("Проверьте APP_ADMIN_EMAIL и длину APP_ADMIN_PASSWORD");
        }
        users.initializeAccounts(administrator);
    }
}
