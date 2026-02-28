package com.DMS.Project.Service;

import java.util.List;
import java.util.Optional;

import com.DMS.Project.Entity.Needy;
import com.DMS.Project.Entity.User;

public interface NeedyService {
    Needy savNeedy(Needy needy,User user);
    Optional<Needy> getNeedyById(Long id);
    Optional<Needy> updateNeedy(Needy needy,User user);
    List<Needy> getNeedsByUser(User user);
    void deleteNeedyById(Long id,User user);
    Needy getUserByEmail(String email);
}
