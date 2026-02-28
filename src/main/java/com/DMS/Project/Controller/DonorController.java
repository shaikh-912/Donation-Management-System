package com.DMS.Project.Controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/Donor")
@PreAuthorize("hasRole('DONOR')")
public class DonorController {

    @GetMapping("/dashboard")
    public String dashboard(){
        return "Donor/dashboard";
    }
}
