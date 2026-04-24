package com.pos.axispos.Controllers;

import com.pos.axispos.DTO.MessageDTO;
import com.pos.axispos.Entities.User;
import com.pos.axispos.ServiceEmail.EmailService;
import com.pos.axispos.Services.Authenticate.IAuthenticateService;
import com.pos.axispos.Validation.ValidationFields;
import jakarta.mail.MessagingException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthenticateController {

    @Autowired
    private ValidationFields validationFields;

    @Autowired
    IAuthenticateService iAuthenticateService;

    @Autowired
    private EmailService emailService;


    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody User user, BindingResult result) throws MessagingException {
        MessageDTO message = new MessageDTO();
        if (result.hasErrors()){
            return validationFields.validation(result);
        }
        User userBd = iAuthenticateService.createUser(user);
        if (userBd == null){
            message.setMessage("Error al crear el usuario");
            message.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(message);
        }
        emailService.sendEmailCreateAccount(userBd.getEmail(), userBd.getName(), userBd.getToken());
        message.setMessage("Cuenta registrada, revisa tu email");
        message.setStatusCode(HttpStatus.CREATED.value());
        return ResponseEntity.status(HttpStatus.CREATED.value()).body(message);
    }

    @PostMapping("/confirm-account")
    public ResponseEntity<?> confirmAccountToken(@RequestBody Map<String, String> token){
        MessageDTO message = new MessageDTO();
        Optional<User> userBd = iAuthenticateService.confirmAccountToken(token.get("token"));
        if (userBd.isEmpty()){
            message.setMessage("Error al confirmar la cuenta, token invalido o no existe");
            message.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(message);
        }
        message.setMessage("Cuenta confirmada, puedes iniciar sesión");
        message.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.status(HttpStatus.OK).body(message);
    }

    @PostMapping("/search-account")
    public ResponseEntity<?> searchAccountToken(@RequestBody Map<String, String> email){
        MessageDTO message = new MessageDTO();
        Boolean existsByEmail = iAuthenticateService.existsByEmail(email.get("email"));
        if (!existsByEmail){
            message.setMessage("Error al buscar la cuenta, el email invalido o no pertenece a una cuenta existente");
            message.setStatusCode(HttpStatus.NOT_FOUND.value());
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(message);
        }
        Optional<User> userOptional = iAuthenticateService.generateTokenRecoverPassword(email.get("email"));
        if (userOptional.isEmpty()){
            message.setMessage("Error al crear el token");
            message.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(message);
        }
        try {
            User userBd = userOptional.get();
            emailService.sendEmailSearchAccountToken(userBd.getEmail(), userBd.getName(), userBd.getToken());;
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
        message.setMessage("Token generado, Revisa tu email");
        message.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.status(HttpStatus.OK.value()).body(message);
    }

    @PostMapping("/validate-token")
    public ResponseEntity<?> validateToken(@RequestBody Map<String, String> token){
        MessageDTO message = new MessageDTO();
        boolean tokenExist = iAuthenticateService.validateToken(token.get("token"));
        if (!tokenExist){
            message.setMessage("Token no valido");
            message.setStatusCode(HttpStatus.NOT_FOUND.value());
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(message);
        }
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PostMapping("/change-password/{token}")
    public ResponseEntity<?> changePassword(@PathVariable String token,  @RequestBody Map<String, String> password){
        MessageDTO message = new MessageDTO();
        boolean tokenExist = iAuthenticateService.validateToken(token);
        if (!tokenExist){
            message.setMessage("Token no valido");
            message.setStatusCode(HttpStatus.NOT_FOUND.value());
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(message);
        }

        User userOptional = iAuthenticateService.changePassword(token, password.get("password"));
        if (userOptional == null){
            message.setMessage("Error al cambiar el password");
            message.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(message);
        }

        message.setMessage("Cuenta restablecida, puedes iniciar sesion");
        message.setStatusCode(HttpStatus.OK.value());
        return ResponseEntity.status(HttpStatus.OK.value()).body(message);
    }


}
