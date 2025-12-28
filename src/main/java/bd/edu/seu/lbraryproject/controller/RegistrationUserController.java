package bd.edu.seu.lbraryproject.controller;

import bd.edu.seu.lbraryproject.model.User;
import bd.edu.seu.lbraryproject.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationUserController {


        private final UserService userService;


        public RegistrationUserController(UserService userService) {
            this.userService = userService;

        }

//login page er register as a member e click korle registration page e ashbe
        @GetMapping("/register")    //html e ase
        public String registrationPage(Model model) {
            model.addAttribute("user", new User());
            return "registration";
        }

//registration korar jonno info diye register button e click korle
//reg korar shmy dekhbe email ta age theke exist kore nki(age theke same email diye kew reg korse kew nki)
//reg er shmy email ta age theke exist korle error dekhabe or exist na korle reg kore login e jabe
        @PostMapping("/register")
        public String registerMember(@ModelAttribute User user, Model model) {
            if(userService.existsByEmail(user.getEmail()))  //ei existByEmail ashce service er method theke
            {
                model.addAttribute("error", "Email already exists");
                return "registration";
            }
            userService.createMember(user);
            return "redirect:/login";
        }
    }

