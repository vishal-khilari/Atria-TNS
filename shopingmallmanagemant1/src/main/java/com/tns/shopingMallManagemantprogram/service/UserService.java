package com.tns.shopingMallManagemantprogram.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tns.shopingMallManagemantprogram.entity.Userdemo;
import com.tns.shopingMallManagemantprogram.repository.Userrepo;

@Service
public class UserService {

    @Autowired
    private Userrepo ur;

    public Userdemo registeruser(Userdemo u) {
        return ur.save(u);
    }

    public List<Userdemo> getusers() {
        return (List<Userdemo>) ur.findAll();
    }

    public void deleteuser(Long id) {
        ur.deleteById(id);
    }

    public Userdemo updateuser(Long id, Userdemo u) {
        u.setId(id);
        return ur.save(u);
    }
}