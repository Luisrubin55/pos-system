package com.pos.axispos.Controllers;

import com.pos.axispos.DTO.MessageDTO;
import com.pos.axispos.Entities.User;
import com.pos.axispos.Services.Users.IUserService;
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
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private ValidationFields validationFields;

    @Autowired
    private IUserService iUserService;



}
