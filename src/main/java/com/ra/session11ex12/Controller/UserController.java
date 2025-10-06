package com.ra.session11ex12.Controller;

import com.ra.session11ex12.model.dto.UserLoginDTO;
import com.ra.session11ex12.model.dto.UserRegisterDTO;
import com.ra.session11ex12.model.entity.User;
import com.ra.session11ex12.model.entity.UserLogin;
import com.ra.session11ex12.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("userRegisterDTO", new UserRegisterDTO());
        return "register";
    }

    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("userRegisterDTO") UserRegisterDTO dto,
                           BindingResult result,
                           Model model) {
        if (result.hasErrors()) {
            return "register"; // có lỗi validate thì quay lại form
        }

        if (userService.checkUsernameExited(dto.getUsername())) {
            result.rejectValue("username", "error.userRegisterDTO", "Username đã tồn tại");
            return "register";
        }

        userService.register(dto);
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("userLoginDTO", new UserLoginDTO());
        return "login";
    }


    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("userLoginDTO") UserLoginDTO dto,
                        BindingResult result,
                        Model model) {
        if (result.hasErrors()) {
            return "login";
        }

        User user = userService.login(dto);
        if (user == null) {
            model.addAttribute("error", "Sai username hoặc password");
            return "login";
        }

        return "redirect:/products";
    }

    /**
     * GET /auth/list -> danh sách user (chỉ test hiển thị)
     */
    @GetMapping("/list")
    public String listUsers(Model model) {
        List<User> users = userService.findAll();
        model.addAttribute("users", users);
        model.addAttribute("currentUser", UserLogin.user); // user hiện tại đang login
        return "product";
    }

    /**
     * GET /auth/logout -> xử lý logout
     */
    @GetMapping("/logout")
    public String logout() {
        userService.logout();
        return "redirect:/login";
    }
}