package com.ra.session11ex12.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserLoginDTO {
    //Tên unique không trống
    @NotBlank(message = "UserName không được để trống")
    private String username;
    @NotBlank(message = "Password không được để trống ")
    private String password;

}
