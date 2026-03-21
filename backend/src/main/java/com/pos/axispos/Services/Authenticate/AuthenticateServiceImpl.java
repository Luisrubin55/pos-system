package com.pos.axispos.Services.Authenticate;

import com.pos.axispos.DTO.UserRequestDTO;
import com.pos.axispos.Entities.Rol;
import com.pos.axispos.Entities.User;
import com.pos.axispos.Repositories.UserRepository;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;

@Service
public class AuthenticateServiceImpl implements IAuthenticateService{

    @Autowired
    private UserRepository userRepository;

    @Override
    @Transactional
    public User createUser(UserRequestDTO userReq) {
        User user = new User();
        Random random = new Random();

        user.setName(userReq.getName());
        user.setPaternalSurname(userReq.getPaternalSurname());
        user.setMaternalSurename(userReq.getMaternalSurename());
        user.setBirthdate(userReq.getBirthdate());
        user.setEmail(userReq.getEmail());
        user.setPassword(userReq.getPassword());
        String username = Strings.concat(user.getName().split(" ")[0], user.getPaternalSurname() + random.nextInt(10000));
        user.setUsername(username);
        user.setActive(false);
        String cadena = String.valueOf(System.currentTimeMillis());
        long token = Long.parseLong(cadena.substring(0, 9));
        user.setToken(Long.toString(token));
        user.setRol(Rol.ADMIN);
        return userRepository.save(user);
    }

    @Override
    public Boolean existsByEmail(String email) {
        return null;
    }
}
