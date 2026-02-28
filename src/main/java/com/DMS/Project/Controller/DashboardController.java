package com.DMS.Project.Controller;

import com.DMS.Project.Entity.User;
import com.DMS.Project.helper.Role;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication) {

        if (authentication == null || !(authentication.getPrincipal() instanceof User)) {
            return "redirect:/login";
        }

        User user = (User) authentication.getPrincipal();

        // Redirect based on role
        Role role = user.getRole();
        if (role == Role.ROLE_ADMIN) {
            return "redirect:/Admin/dashboard";
        } else if (role == Role.ROLE_DONOR) {
            return "redirect:/Donor/dashboard";
        } else if (role == Role.ROLE_NEEDY) {
            return "redirect:/Needy/dashboard";
        } else {
            return "redirect:/home";
        }
    }
}
