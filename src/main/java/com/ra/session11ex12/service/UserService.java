package com.ra.session11ex12.service;

import com.cloudinary.Cloudinary;
import com.ra.session11ex12.model.dto.UserLoginDTO;
import com.ra.session11ex12.model.dto.UserRegisterDTO;
import com.ra.session11ex12.model.entity.User;
import com.ra.session11ex12.model.entity.UserLogin;
import com.ra.session11ex12.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import javax.xml.validation.Validator;
import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CloudinaryService cloudinaryService;
    //Kiểm tra username tồn tại chưa
    @Transactional()
    public boolean checkUsernameExited(String Username){
        return userRepository.findUserByUsername(Username) != null;
    }
    //đăng ký user mới
    @Transactional
    public User register(UserRegisterDTO dto){
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setPassword(dto.getPassword());
        user.setEmail(dto.getEmail());
        //Xử lý upload avatar
        MultipartFile avatarFile = dto.getAvatar();
        if (avatarFile != null&&!avatarFile.isEmpty()) {
String url=cloudinaryService.upload(avatarFile);
user.setAvatar(url);
        }
        userRepository.save(user);
        return user;
    }
    //Đăng nhập
    @Transactional
    public User login(UserLoginDTO dto){
        User user = userRepository.login(dto.getUsername(),dto.getPassword());
        if(user!=null){
            UserLogin.user=user;
        }
        return user;
    }
    @Transactional
    public List<User> findAll() {
        return userRepository.findAll();
    }

    /**
     * Logout -> reset lại session
     */
    public void logout() {
        UserLogin.user = null;
    }
}
