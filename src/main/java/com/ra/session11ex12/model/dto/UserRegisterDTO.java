package com.ra.session11ex12.model.dto;

import com.ra.session11ex12.vadilator.UniqueUsername;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

//Xử lí lỗi trong đăng nhaaaapgoofm không blank username và pasword
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class UserRegisterDTO {
@NotBlank(message = "UserName không được để trống ")
    @UniqueUsername
    private String username;
@NotBlank(message = "Password không được để trống")
    @Size(min=6,message = "Password phải lớn hơn 6 ký tự ")
    private String password;
@NotBlank(message = "Email không được để trống")
@Email(message = "email không đúng định dạng ")
private String email;
@NotBlank(message = "Phone không được để trống")
@Pattern(regexp =  "^(03|05|07|08|09)\\d{8}$",message = "Số diện thoại phải từ 10 số và bắt đầu bằng 03,05,07,08,09")
private String phone;
private MultipartFile avatar;
}
