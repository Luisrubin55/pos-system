package com.pos.axispos.Validation;

import com.pos.axispos.Services.Authenticate.IAuthenticateService;
import com.pos.axispos.Services.Users.IUserService;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ExistsByEmailValidation implements ConstraintValidator<ExistsByEmail, String> {

    @Autowired
    private IAuthenticateService iAuthenticateService;

    @Override
    public boolean isValid(String email, ConstraintValidatorContext constraintValidatorContext) {
        if (iAuthenticateService == null) return false;
        return !iAuthenticateService.existsByEmail(email);
    }
}
