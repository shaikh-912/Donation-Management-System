package com.DMS.Project.Service;

import java.util.List;
import java.util.Optional;

import com.DMS.Project.Entity.User;

public interface UserService {
    User savUser(User user);
    Optional<User> getUserById(String id);
    Optional<User> updateUser(User user);
    void deleteUserById(String id);
    boolean isUserExist(String id);
    List<User> getAllUser();
    User getUserByEmail(String email);
}
