package com.example.mindmesh.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.mindmesh.entity.KnowledgeGraphEntity;
import com.example.mindmesh.services.KnowledgeGraphServices;

import jakarta.validation.Valid;
@RestController
public class KnowledgeGraphController {
        @Autowired
    KnowledgeGraphServices kuser;
    @PostMapping("/saves")
    public KnowledgeGraphEntity saveData(@Valid @RequestBody KnowledgeGraphEntity data) {
        return kuser.saveData(data);
    }
@GetMapping("/getsk")
    public List<KnowledgeGraphEntity> getData() {
        return kuser.getAllData();
    }

    @GetMapping("/kget/{id}")
    public KnowledgeGraphEntity getUserData(@PathVariable Long id)
    {
        return kuser.getUserDetails(id);
    }
        @PutMapping("/putk/{id}")
    public KnowledgeGraphEntity updateData(@PathVariable Long id, @RequestBody KnowledgeGraphEntity data) {
        return kuser.updateDatabase(id, data);
    }
    @DeleteMapping("/delk/{id}")
    public String deleteUserData(@PathVariable Long id)
    {
        return kuser.getDelete(id);
    }
    @PatchMapping("/patchk/{id}")
public KnowledgeGraphEntity patchKnowledge(@PathVariable Long id,@RequestBody KnowledgeGraphEntity data) {
    return kuser.patchKnowledge(id, data);
}
}
