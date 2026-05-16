package com.prudhvi.spring_ecommerce.DTO;

import org.jspecify.annotations.Nullable;
import lombok.Data;

@Data
public class loginRequestDto {
    private String email;
    private String password;


}
