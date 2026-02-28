package com.DMS.Project.Controller;

import java.net.http.HttpRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.DMS.Project.Config.SpringSecurityConfig;
import com.DMS.Project.Config.Form.UserForm;
import com.DMS.Project.Entity.User;
import com.DMS.Project.Service.UserService;
import com.DMS.Project.helper.EmailAlreadyExistsException;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@Controller
public class PageController {

    @Autowired
    private UserService userService;

     @RequestMapping("/")
    public String index(){
        return "home";
    }
    @RequestMapping("/home")
    public String homePage(){
        return "home";
    }
    @RequestMapping("/request")
    public String requestPage(){
        return "request";
    }
    @RequestMapping("/login")
    public String loginPage(){
        return "login";
    }
    @RequestMapping("/signup")
    public String signupPage(org.springframework.ui.Model model){
        UserForm userForm=new UserForm();
        model.addAttribute("userForm", userForm);
        return "signup";
    }
  

    @Autowired
    private AuthenticationManager authenticationManager;
    @RequestMapping(value = "/do-register")
    public String doSignup(@Valid @ModelAttribute("userForm") UserForm userForm,HttpServletRequest request, BindingResult result,org.springframework.ui.Model model){

        // System.out.println(userForm);
        if(result.hasErrors()){
            return "signup";
        }
        try{
            User user=new User();
            user.setName(userForm.getName());
            user.setEmail(userForm.getEmail());
            user.setPassword(userForm.getPassword());
            user.setRole(userForm.getRole());
            User savedUser=userService.savUser(user);
            System.out.println("user save successfully "+savedUser);

            //atuo Authenticate user
            UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(
                userForm.getEmail()
                , userForm.getPassword());
            org.springframework.security.core.Authentication authentication= authenticationManager.authenticate(authToken);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            request.getSession().setAttribute(
                HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY,
                SecurityContextHolder.getContext());



           if (savedUser.getRole().name().equals("ROLE_DONOR")) {
            return "redirect:/Donor/dashboard";
        } else if (savedUser.getRole().name().equals("ROLE_NEEDY")) {
            return "redirect:/Needy/dashboard";
        }else if(savedUser.getRole().name().equals("ROLE_USER")){
            return "redirect:/home";
        }
         else {
            return "redirect:/Admin/dashboard";
        }
        }catch(EmailAlreadyExistsException e){
            model.addAttribute("emailError", e.getMessage());
            return "signup";
        }
         
    }
    @RequestMapping("/postNeed")
    public String postNeedPage(){
        return "postNeed";
    }
}
