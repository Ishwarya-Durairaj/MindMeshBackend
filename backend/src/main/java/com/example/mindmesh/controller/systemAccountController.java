package com.example.mindmesh.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PatchMapping;
import com.example.mindmesh.entity.systemAccountEntity;
import com.example.mindmesh.services.systemAccountServices;

import jakarta.validation.Valid;
@RestController
public class systemAccountController{
    @Autowired
    systemAccountServices cuser;
    @PostMapping("/auth/save")
    public systemAccountEntity saveData(@Valid @RequestBody systemAccountEntity data) {
        return cuser.saveData(data);
    }
    
    // @PostMapping("/get/gmail")
    // public String generateToken(@RequestParam("mail") String email)
    // {
    //     return cuser.generateToken(email);
    // }

@GetMapping("/gets")
    public List<systemAccountEntity> getData() {
        return cuser.getAllData();
    }

    @GetMapping("/sget/{id}")
    public systemAccountEntity getUserData(@PathVariable long id)
    {
        return cuser.getUserDetails(id);
    }
    @PutMapping("/puts/{id}")
    public systemAccountEntity updateData(@PathVariable long id, @RequestBody systemAccountEntity data) {
        return cuser.updateDatabase(id, data);
    }
    @DeleteMapping("/dels/{id}")
    public String deleteUserData(@PathVariable long id)
    {
        return cuser.getDelete(id);
    }
    @PatchMapping("/patchs/{id}")
public systemAccountEntity patchData(@PathVariable Long id,@RequestBody systemAccountEntity data) {
    return cuser.patchData(id, data);
}
}
