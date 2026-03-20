package com.pos.axispos.Services.Authenticate;

import com.pos.axispos.DTO.UserRequestDTO;
import com.pos.axispos.Entities.User;

public interface IAuthenticateService {
    User createUser(UserRequestDTO user);
    Boolean existsByEmail(String email);
}
