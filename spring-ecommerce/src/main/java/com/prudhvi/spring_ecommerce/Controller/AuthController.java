package com.prudhvi.spring_ecommerce.Controller;

import com.prudhvi.spring_ecommerce.DTO.UserrequestDto;
import com.prudhvi.spring_ecommerce.DTO.UserresponseDto;
import com.prudhvi.spring_ecommerce.DTO.loginRequestDto;
import com.prudhvi.spring_ecommerce.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public UserresponseDto register(@RequestBody UserrequestDto dto) {
        return userService.register(dto);
    }

    @PostMapping("/login")
    public String login(@RequestBody loginRequestDto dto){
        return userService.login(dto);
    }

}
