package com.example.busan_visit.web;

import com.example.busan_visit.domain.SiteUser;
import com.example.busan_visit.repository.SiteUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class AuthController {

    private final SiteUserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           @RequestParam String nickname,
                           Model model,
                           RedirectAttributes ra) {
        if (username.isBlank() || password.isBlank() || nickname.isBlank()) {
            model.addAttribute("error", "모든 항목을 입력해주세요.");
            return "register";
        }
        if (userRepo.findByUsername(username).isPresent()) {
            model.addAttribute("error", "이미 사용중인 아이디입니다.");
            return "register";
        }
        userRepo.save(new SiteUser(username, passwordEncoder.encode(password), nickname));
        ra.addFlashAttribute("success", "회원가입이 완료됐습니다. 로그인해주세요.");
        return "redirect:/login";
    }
}
