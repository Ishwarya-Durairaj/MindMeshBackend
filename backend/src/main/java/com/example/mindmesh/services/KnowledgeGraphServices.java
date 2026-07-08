package com.example.mindmesh.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.mindmesh.entity.KnowledgeGraphEntity;
import com.example.mindmesh.exception.ResourceNotFoundException;
import com.example.mindmesh.repository.KnowledgeGraphRepository;


@Service
public class KnowledgeGraphServices {
    @Autowired
    KnowledgeGraphRepository repo;
    public KnowledgeGraphEntity saveData(KnowledgeGraphEntity data){
        return repo.save(data);
        
    }
    public List<KnowledgeGraphEntity>getAllData(){
        return repo.findAll();
    }
    public KnowledgeGraphEntity getUserDetails(Long id) {
    return repo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Knowledge Graph not found with id : " + id));
    }

    public KnowledgeGraphEntity updateDatabase(Long id, KnowledgeGraphEntity data)
    {
        KnowledgeGraphEntity viewData = repo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Knowledge Graph not found with id : " + id));
        viewData.setId(data.getId());
        viewData.setTitle(data.getTitle());
        viewData.setDescription(data.getDescription());
        viewData.setCreatedAt(data.getCreatedAt());
        viewData.setOwnerId(data.getOwnerId());
        return repo.save(viewData);
    }
    public String getDelete(Long id)
    {
        KnowledgeGraphEntity viewData = repo.findById(id).orElseThrow(() ->new ResourceNotFoundException("Knowledge Graph not found with id : " + id));
        repo.delete(viewData);
        return "User deleted successfully";
    }
    public KnowledgeGraphEntity patchKnowledge(Long id,KnowledgeGraphEntity data) {

    KnowledgeGraphEntity existing = repo.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Knowledge Graph not found with id : " + id));

    if (data.getTitle() != null)
        existing.setTitle(data.getTitle());

    if (data.getDescription() != null)
        existing.setDescription(data.getDescription());
    // Continue for every field in your entity

    return repo.save(existing);
}
}
