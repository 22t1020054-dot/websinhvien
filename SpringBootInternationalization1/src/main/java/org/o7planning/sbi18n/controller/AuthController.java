package org.o7planning.sbi18n.controller;
import org.o7planning.sbi18n.entity.UserDto;
import org.o7planning.sbi18n.entity.UserEntity;
import org.o7planning.sbi18n.respository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("userDto", new UserDto());
        return "login";
    }

    @PostMapping("/login")
    public String loginUser(@Valid @ModelAttribute("userDto") UserDto userDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "login";	
        }

        UserEntity user = userRepository.findByUsername(userDto.getUsername());

        if (user == null || !passwordEncoder.matches(userDto.getPassword(), user.getPassword())) {
            model.addAttribute("error", "Invalid username or password");
            return "login";
        }

        return "redirect:/home";
    }
//    @PostMapping("/login")
//    public String loginUser(@RequestParam String username, @RequestParam String password, Model model) {
//        UserEntity user = userRepository.findByUsername(username);
//
//        if (user == null || !passwordEncoder.matches(password, user.getPassword())) {
//            model.addAttribute("error", "Invalid username or password");
//            return "login";
//        }
//
//        return "redirect:/home"; // Đăng nhập thành công, chuyển hướng tới trang chủ
//    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userDto", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("userDto") UserDto userDto, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            return "register";
        }

        if (userRepository.existsByUsername(userDto.getUsername())) {
            bindingResult.rejectValue("username", "duplicate", "Username already exists");
            return "register";
        }

        UserEntity user = new UserEntity();
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setEnabled(true);
        userRepository.save(user);

        return "redirect:/";
    }
}
