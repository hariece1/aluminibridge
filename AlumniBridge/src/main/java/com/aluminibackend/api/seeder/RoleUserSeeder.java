package com.aluminibackend.api.seeder;

import com.aluminibackend.api.module.user.entity.User;
import com.aluminibackend.api.module.user.enums.AccountType;
import com.aluminibackend.api.module.user.enums.UserRole;
import com.aluminibackend.api.module.user.enums.UserStatus;
import com.aluminibackend.api.module.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class RoleUserSeeder implements ApplicationRunner {

    private static final String SEED_COMMAND = "seed-roles";
    private static final String DEFAULT_PASSWORD = "Check@rolenow26";
    // .\mvnw.cmd spring-boot:run -Dspring-boot.run.arguments="--seed-roles"
    private static final Map<UserRole, String> ROLE_EMAILS = Map.of(
            UserRole.ADMIN, "admin@cognizant.com",
            UserRole.HRBP, "hrbp@cognizant.com",
            UserRole.IT_OPS, "itops@cognizant.com",
            UserRole.ALUMNI_RELATIONS, "alumnirelations@cognizant.com",
            UserRole.TALENT_ACQUISITION, "talentacquisition@cognizant.com",
            UserRole.EMPLOYEE, "employee@cognizant.com"
    );

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(ApplicationArguments args) {
        if (!args.containsOption(SEED_COMMAND) && !args.getNonOptionArgs().contains(SEED_COMMAND)) {
            return;
        }

        ROLE_EMAILS.forEach(this::upsertRoleUser);
    }

    private void upsertRoleUser(UserRole role, String email) {
        User user = userRepository.findByEmail(email)
                .orElseGet(() -> User.builder()
                        .employeeId("SEED-" + role.name())
                        .email(email)
                        .build());

        user.setName(displayName(role));
        user.setRole(role);
        user.setPhone("0000000000");
        user.setPassword(passwordEncoder.encode(DEFAULT_PASSWORD));
        user.setAccountType(AccountType.ACTIVE);
        user.setStatus(UserStatus.ACTIVE);

        userRepository.save(user);
    }

    private String displayName(UserRole role) {
        return switch (role) {
            case ADMIN -> "Seed Admin";
            case HRBP -> "Seed HRBP";
            case IT_OPS -> "Seed IT Ops";
            case ALUMNI_RELATIONS -> "Seed Alumni Relations";
            case TALENT_ACQUISITION -> "Seed Talent Acquisition";
            case EMPLOYEE -> "Seed Employee";
        };
    }
}
