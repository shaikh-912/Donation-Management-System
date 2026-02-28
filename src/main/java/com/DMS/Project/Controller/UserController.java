package com.DMS.Project.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
// @RequestMapping("/User")
@PreAuthorize("hasRole('USER')")
public class UserController {

    @GetMapping("/home")
    public String userHome(){
        return "home";
    }
}
