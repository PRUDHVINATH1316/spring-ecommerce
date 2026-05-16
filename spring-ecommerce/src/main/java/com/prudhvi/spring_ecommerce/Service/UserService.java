package com.prudhvi.spring_ecommerce.Service;

import com.prudhvi.spring_ecommerce.DTO.UserrequestDto;
import com.prudhvi.spring_ecommerce.DTO.UserresponseDto;
import com.prudhvi.spring_ecommerce.DTO.loginRequestDto;
import com.prudhvi.spring_ecommerce.Entity.User;
import com.prudhvi.spring_ecommerce.Repository.Userrepository;
import com.prudhvi.spring_ecommerce.Security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private Userrepository userrepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public UserresponseDto register(UserrequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole("USER");
        User savedUser = userrepository.save(user);

        UserresponseDto res = new UserresponseDto();
        res.setId(savedUser.getId());
        res.setName(savedUser.getName());
        res.setEmail(savedUser.getEmail());
        return res;
    }

    public String login(loginRequestDto dto) {
        User user = userrepository.findByEmail(dto.getEmail());

        if(user == null){
            throw new RuntimeException("User not Found");
        }
        if(!passwordEncoder.matches(dto.getPassword(), user.getPassword())){
                throw new RuntimeException("Password not match");
        }
        return jwtUtil.generateToken(user.getEmail(),user.getRole());
    }
}
