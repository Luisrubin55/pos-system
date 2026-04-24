package com.pos.axispos.Services.Authenticate;

import com.pos.axispos.DTO.UserRequestDTO;
import com.pos.axispos.Entities.Rol;
import com.pos.axispos.Entities.User;
import com.pos.axispos.Repositories.AuthenticateRepository;
import com.pos.axispos.Repositories.UserRepository;
import org.apache.logging.log4j.util.Strings;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.Random;

@Service
public class AuthenticateServiceImpl implements IAuthenticateService{

    @Autowired
    private AuthenticateRepository authenticateRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public User createUser(User userReq) {
        User user = new User();
        Random random = new Random();

        user.setName(userReq.getName());
        user.setPaternalSurname(userReq.getPaternalSurname());
        user.setMaternalSurename(userReq.getMaternalSurename());
        user.setBirthdate(userReq.getBirthdate());
        user.setEmail(userReq.getEmail());
        String password = passwordEncoder.encode(userReq.getPassword());
        user.setPassword(password);
        String username = Strings.concat(user.getName().split(" ")[0], user.getPaternalSurname() + random.nextInt(10000));
        user.setUsername(username);
        user.setActive(false);
        String cadena = String.valueOf(System.currentTimeMillis());
        long token = Long.parseLong(cadena.substring(0, 9));
        user.setToken(Long.toString(token));
        user.setRol(Rol.ADMIN);
        return authenticateRepository.save(user);
    }

    @Override
    public Optional<User> generateTokenRecoverPassword(String email) {
        Optional<User> userBd = authenticateRepository.findByEmail(email);
        if (userBd.isEmpty()){
            return Optional.empty();
        }
        User newToken = userBd.orElseThrow();
        String cadena = String.valueOf(System.currentTimeMillis());
        long token = Long.parseLong(cadena.substring(0, 9));
        newToken.setToken(Long.toString(token));
        return Optional.of(authenticateRepository.save(newToken));
    }

    @Override
    public boolean validateToken(String token) {
        return authenticateRepository.existsByToken(token);
    }

    @Override
    public User changePassword(String token, String newPassword) {
        Optional<User> userOptional = authenticateRepository.findByToken(token);
        if (userOptional.isEmpty()){
            return null;
        }
        User userBd = userOptional.get();
        userBd.setToken("");
        String password = passwordEncoder.encode(newPassword);
        userBd.setPassword(password);
        return authenticateRepository.save(userBd);
    }

    @Override
    public Optional<User> confirmAccountToken(String token) {
        Optional<User> findUserByToken = authenticateRepository.findByToken(token);
        if (findUserByToken.isEmpty()) {
            return Optional.empty();
        }
        User userConfirm = findUserByToken.orElseThrow();

        if (!userConfirm.getToken().equals(token)) {
            Optional.empty();
        }
        userConfirm.setActive(true);
        userConfirm.setToken("");
        return Optional.of(authenticateRepository.save(userConfirm));
    }

    @Override
    public Boolean existsByEmail(String email) {
        return authenticateRepository.existsByEmail(email);
    }
}
