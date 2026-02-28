package com.DMS.Project.Service.serviceImplement;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DMS.Project.Entity.Needy;
import com.DMS.Project.Entity.NeedyStatus;
import com.DMS.Project.Entity.User;
import com.DMS.Project.Repository.NeedyRepo;
import com.DMS.Project.Service.NeedyService;

@Service
public class NeedImpl implements NeedyService {


    @Autowired
    private NeedyRepo needyRepo;
    @Override
    public Needy savNeedy(Needy needy, User user) {
        needy.setUser(user);
        needy.setStatus(NeedyStatus.PENDING);
        return needyRepo.save(needy);
    }

    @Override
    public Optional<Needy> getNeedyById(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNeedyById'");
    }

    @Override
    public Optional<Needy> updateNeedy(Needy needy, User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'updateNeedy'");
    }

    @Override
    public List<Needy> getNeedsByUser(User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getNeedsByUser'");
    }

    @Override
    public void deleteNeedyById(Long id, User user) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteNeedyById'");
    }

    @Override
    public Needy getUserByEmail(String email) {
       
    return needyRepo.findByUserEmail(email).orElse(null);


    }

    

    

}
