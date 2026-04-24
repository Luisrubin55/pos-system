package com.pos.axispos.Validation;

import com.pos.axispos.Repositories.AuthenticateRepository;
import com.pos.axispos.Services.Authenticate.IAuthenticateService;
import com.pos.axispos.Services.Users.IUserService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExistsByEmailValidation implements ConstraintValidator<ExistsByEmail, String> {

    @Autowired
    private AuthenticateRepository authenticateRepository;

    public ExistsByEmailValidation() {}

    @Override
    public boolean isValid(String email, ConstraintValidatorContext context) {
        if (email == null || email.isBlank()) return true;
        if (authenticateRepository == null) return true;
        return !authenticateRepository.existsByEmail(email);
    }
}