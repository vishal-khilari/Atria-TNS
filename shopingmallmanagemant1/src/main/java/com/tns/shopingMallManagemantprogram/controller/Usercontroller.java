package com.tns.shopingMallManagemantprogram.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.tns.shopingMallManagemantprogram.entity.Userdemo;
import com.tns.shopingMallManagemantprogram.service.UserService;

@RestController
public class Usercontroller {

    @Autowired
    private UserService us;

    @PostMapping("/saveuser")
    public Userdemo registeruser(@RequestBody Userdemo u) {
        return us.registeruser(u);
    }

    @GetMapping("/getuser")
    public List<Userdemo> getuser() {
        return us.getusers();
    }

    @DeleteMapping("/deleteuser/{id}")
    public void deleteuser(@PathVariable("id") Long id) {
        us.deleteuser(id);
    }

    @PutMapping("/updateuser/{id}")
    public Userdemo updateuser(@PathVariable("id") Long id, @RequestBody Userdemo u) {
        return us.updateuser(id, u);
    }
}