package com.DMS.Project.Controller;

import java.util.List;


import org.springframework.beans.
factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.DMS.Project.Entity.Needy;
import com.DMS.Project.Entity.NeedyStatus;
import com.DMS.Project.Repository.NeedyRepo;

@Controller
@RequestMapping("/Admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private NeedyRepo needyRepo;
    @GetMapping("/dashboard")
    public String dashboard(Model model){
        List<Needy> needies = needyRepo.findAll();
        model.addAttribute("needies", needies);
        return "Admin/dashboard";
    }
    @GetMapping("/needy/{id}")
    public String viewNeedyDetails(@PathVariable long id,Model model){
        Needy  needy = needyRepo.findById(id).orElseThrow();
        model.addAttribute("needy", needy);
        return "Admin/needy_details";
    }
    @PostMapping("/needy/approve/{id}")
    public String approveRequest(@PathVariable long id)
    {
        Needy needy = needyRepo.findById(id).orElseThrow();
        needy.setStatus(NeedyStatus.APPROVED);
        needyRepo.save(needy);
        return "redirect:/Admin/dashboard";
    }

    @PostMapping("/needy/reject/{id}")
    public String rejectRequest(@PathVariable long id){
        Needy needy = needyRepo.findById(id).orElseThrow();
        needy.setStatus(NeedyStatus.REJECTED);
        needyRepo.save(needy);
        return "redirect:/Admin/dashboard";
    }
}
