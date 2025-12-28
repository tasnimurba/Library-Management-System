package bd.edu.seu.lbraryproject.controller;

import bd.edu.seu.lbraryproject.model.User;
import bd.edu.seu.lbraryproject.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginUserController {


    private final UserService userService;


    public LoginUserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/")
    public String rootRedirect() {
        return "redirect:/login";
    }


//register page e sign in button e click korle login page e ashbe
    @GetMapping("/login")
        public String loginPage(Model model) {
            model.addAttribute("user", new User());
            return "login";
        }



//login korar pore(login korte parle)
//login korar shmy find korbe j shei email ar pass database e ase nki (reg kora ase nki)
//thakle role onujayee shei page e jabe

    @PostMapping("/submit")
    public String loginSubmit(@ModelAttribute User loginData,
                              Model model) {
        User user = userService.authenticate(loginData.getEmail(), loginData.getPass());

        if(user != null) {
            // Store user in model to pass to dashboard
            model.addAttribute("currentUser", user);

            if("LIBRARIAN".equals(user.getRole())) {
//                return "redirect:/librarian/dashboard";
                return "redirect:/librarian-dashboard";

            } else {
//                return "redirect:/member/dashboard";
                return "redirect:/member-dashboard";
            }
        }
        return "redirect:/login?error=true";
    }
    }

