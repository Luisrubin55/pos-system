package com.pos.axispos.Services.Users;

import com.pos.axispos.Entities.User;

import java.util.Optional;

public interface IUserService {

    Optional<User> getUserById(Long id);
    User deleteUser(Long id);
}
