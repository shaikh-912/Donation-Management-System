package com.DMS.Project.Service.serviceImplement;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.DMS.Project.Entity.Provider;
import com.DMS.Project.Entity.User;
import com.DMS.Project.Repository.UserRepo;
import com.DMS.Project.Service.UserService;
import com.DMS.Project.helper.EmailAlreadyExistsException;
import com.DMS.Project.helper.ResourceNotFound;
import com.DMS.Project.helper.Role;

@Service
public class UserImpl implements UserService{

    @Autowired
    private UserRepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User savUser(User user) {
        if(userRepo.existsByEmail(user.getEmail())){
            throw new EmailAlreadyExistsException("Email alreay Registered..");
        }

        String uId=UUID.randomUUID().toString();
        user.setId(uId);        
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setProvider(Provider.SELF);
        user.setProviderId(null);
       return userRepo.save(user);
    }

    @Override
    public Optional<User> getUserById(String id) {
        return userRepo.findById(id);
    }

    @Override
    public Optional<User> updateUser(User user) {
        User user2=userRepo.findById(user.getId()).orElseThrow(()-> new ResourceNotFound("user Not Found"));
        user2.setName(user.getName());
        user2.setEmail(user.getEmail());
        user2.setPassword(passwordEncoder.encode(user.getPassword()));
        user2.setProviderId(user.getProviderId());
        user2.setProvider(user.getProvider());

        User update=userRepo.save(user2);
        return Optional.ofNullable(update);
    }

    @Override
    public void deleteUserById(String id) {
           User del=userRepo.findById(id).orElseThrow(()-> new ResourceNotFound("user Not Found"));
        userRepo.delete(del);
    }

    @Override
    public boolean isUserExist(String id) {
     User exist=userRepo.findById(id).orElse(null);
     return exist!=null?true:false;
    }

    @Override
    public List<User> getAllUser() {
        return userRepo.findAll();    
    }

    @Override
    public User getUserByEmail(String email) {
       return userRepo.findUserByEmail(email);
    }

}
