package com.pos.axispos.Controllers;

import com.pos.axispos.DTO.MessageDTO;
import com.pos.axispos.DTO.UserRequestDTO;
import com.pos.axispos.Entities.User;
import com.pos.axispos.Services.Authenticate.IAuthenticateService;
import com.pos.axispos.Validation.ValidationFields;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthenticateController {

    @Autowired
    private ValidationFields validationFields;

    @Autowired
    IAuthenticateService iAuthenticateService;


    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequestDTO user, BindingResult result){
        if (result.hasErrors()){
            return validationFields.validation(result);
        }
        MessageDTO message = new MessageDTO();
        User userBd = iAuthenticateService.createUser(user);
        if (userBd == null){
            message.setMessage("Error al crear el usuario");
            message.setStatusCode(HttpStatus.BAD_REQUEST.value());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(message);
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).body(userBd);
    }

}
