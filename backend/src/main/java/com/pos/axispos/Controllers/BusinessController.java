package com.pos.axispos.Controllers;

import com.pos.axispos.Entities.Business;
import com.pos.axispos.Services.Business.IBusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/business")
public class BusinessController {

    @Autowired
    private IBusinessService iBussinessService;

    @PostMapping
    public ResponseEntity<?> createBusiness(@RequestBody Business business){
        return null;
    }
}
