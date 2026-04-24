package com.pos.axispos.Services.Authenticate;

import com.pos.axispos.DTO.UserRequestDTO;
import com.pos.axispos.Entities.User;

import java.util.Optional;

public interface IAuthenticateService {
    User createUser(User user);
    Optional<User> confirmAccountToken(String token);
    Optional<User> generateTokenRecoverPassword(String email);
    boolean validateToken(String token);
    User changePassword(String token, String newPassword);
    Boolean existsByEmail(String email);
}
