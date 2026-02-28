package com.DMS.Project.Controller;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.Principal;
import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.DMS.Project.Config.Form.NeedyForm;
import com.DMS.Project.Entity.Needy;
import com.DMS.Project.Entity.NeedyStatus;
import com.DMS.Project.Entity.User;
import com.DMS.Project.Repository.NeedyRepo;
import com.DMS.Project.Repository.UserRepo;
import com.DMS.Project.Service.NeedyService;
import com.DMS.Project.Service.UserService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/Needy")
@PreAuthorize("hasRole('NEEDY')")
public class NeedyController {
    @Autowired
    private UserService userService;
    @Autowired
    private NeedyRepo needyRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private NeedyService needyService;


    @GetMapping("/dashboard")
    public String dashboard(Model model, Principal principal) 
    {
       String email=principal.getName();
       Needy needy=needyService.getUserByEmail(email);
       model.addAttribute("needy", needy);
        return "Needy/dashboard";
    } 
    
    @GetMapping("/postNeed")
    public String postNeedPage(Model model) {
        Needy needy=new Needy();
        model.addAttribute("needy", needy);
        return "Needy/postNeed";
    }
    @RequestMapping(value = "/post-needRegister")
    public String doRegister(Principal principal,@Valid @ModelAttribute("needy") Needy needy,
        BindingResult result,
        RedirectAttributes redirectAttributes,
        @RequestParam("idProof") MultipartFile idProof,
        @RequestParam("supportingDoc") MultipartFile supportingDoc
    )throws Exception{
        //set user    
        User user=userRepo.findByEmail(principal.getName()).orElseThrow(()-> new UsernameNotFoundException("user Not Found."));
        needy.setUser(user);

        //Payment Validation

        boolean hasUpi=needy.getUpiID() !=null && !needy.getUpiID().isEmpty();
        boolean hasBank=needy.getAccountNumber() != null && !needy.getAccountNumber().isEmpty();

        if (!hasUpi && !hasBank) {
            result.reject("paymentError", "At least one payment method is required");
        }

        // If only UPI filled → clear bank
if (hasUpi && !hasBank) {
    needy.setAccountHolderName(null);
    needy.setBankName(null);
    needy.setAccountNumber(null);
    needy.setIfscCode(null);
}
if (hasBank && !hasUpi) {
    needy.setUpiID(null);
    needy.setUpiHolderName(null);
}
        // DeadLine validation

        if(needy.getDeadlineDate()!=null &&
            needy.getDeadlineDate().isAfter(LocalDate.now())){
                    result.rejectValue("deadlineDate", "error.deadlineDate",
                            "Deadline must be a future date");
                }

                if(result.hasErrors()){
                    return "Needy/postNeed";
                }
        //File Upload (id proof)
        if(!idProof.isEmpty()){
            String uploadDir= System.getProperty("user.dir")
        + "/src/main/resources/static/UploadProof/IdProof/";
            File  uploadpath=new File(uploadDir);
            if(!uploadpath.exists()) uploadpath.mkdirs();
            
            String fileName=System.currentTimeMillis()+"_"+idProof.getOriginalFilename();
            idProof.transferTo(new File(uploadDir + fileName));
            needy.setIdProofFile(fileName);
        }

        // FILE UPLOAD - SUPPORTING DOC
        // =============================
        if (!supportingDoc.isEmpty()) {
            String uploadDir = System.getProperty("user.dir")
        + "/src/main/resources/static/UploadProof/SuportingDoc/";
            File uploadPath = new File(uploadDir);
            if (!uploadPath.exists()) uploadPath.mkdirs();

            String fileName = System.currentTimeMillis() + "_" + supportingDoc.getOriginalFilename();
            supportingDoc.transferTo(new File(uploadDir + fileName));
            needy.setSupportingDocument(fileName);
        }

        // ================= PAYMENT LOGIC =================

// If UPI is filled → clear bank details
                if (needy.getUpiID() != null && !needy.getUpiID().trim().isEmpty()) {

                    needy.setAccountHolderName(null);
                    needy.setBankName(null);
                    needy.setAccountNumber(null);
                    needy.setIfscCode(null);
                }

                // If Bank account number is filled → clear UPI details
                else if (needy.getAccountNumber() != null && !needy.getAccountNumber().trim().isEmpty()) {

                    needy.setUpiID(null);
                    needy.setUpiHolderName(null);
                }

// If both empty → everything remains null (optional)
        needy.setStatus(NeedyStatus.PENDING);
        needyRepo.save(needy);
        System.out.println("hello world");
       redirectAttributes.addFlashAttribute("successMessage",
        "Your request has been submitted successfully and is under review.");

        return "redirect:/Needy/dashboard";
    }

}
