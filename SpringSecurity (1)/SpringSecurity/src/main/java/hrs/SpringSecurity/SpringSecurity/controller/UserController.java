package hrs.SpringSecurity.SpringSecurity.controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(path = "/auth")
public class UserController {

    @GetMapping("/welcome")
    public String testWelcome() {
        return "Working";
    }
    Post
}
