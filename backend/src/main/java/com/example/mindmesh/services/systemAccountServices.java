package com.example.mindmesh.services;

import java.security.Key;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.mindmesh.entity.systemAccountEntity;
import com.example.mindmesh.exception.ResourceNotFoundException;
import com.example.mindmesh.repository.systemAccountRepository;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Service
public class systemAccountServices {
    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.exp}")
    private long exp;
    @Autowired
    systemAccountRepository repo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    public systemAccountEntity saveData(systemAccountEntity data){
        data.setPassword(passwordEncoder.encode(data.getPassword()));
        return repo.save(data);
    }
    public List<systemAccountEntity>getAllData(){
        return repo.findAll();
    }
    public systemAccountEntity getUserDetails(long id){
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "System Account not found with id : " + id));
    }
    public systemAccountEntity updateDatabase(long id, systemAccountEntity data)
    {
        systemAccountEntity viewData = repo.findById(id).orElseThrow(() ->new ResourceNotFoundException("System Account not found with id : " + id));
        //viewData.setId(data.getId());
        viewData.setname(data.getname());
        viewData.setPassword(passwordEncoder.encode(data.getPassword()));
        viewData.setRole(data.getRole());
        viewData.setStatus(data.getStatus());
        viewData.setEmail(data.getEmail());
        return repo.save(viewData);
        
    }
    public String generateToken(String email)
    {
        return Jwts.builder().subject(email).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+exp))
                    .signWith(getKeys())
                    .compact();
    }
    private Key getKeys()
    {
        return Keys.hmacShaKeyFor(secret.getBytes());
    }
    public String getDelete(Long id)
    {
        systemAccountEntity viewData=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("System Account not found with id : " + id));
        repo.delete(viewData);
        return "User deleted successfully";
    }
    public systemAccountEntity patchData(Long id, systemAccountEntity data) {

    systemAccountEntity existing = repo.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "System Account not found with id : " + id));

    if (data.getname() != null)
        existing.setname(data.getname());

    if (data.getEmail() != null)
        existing.setEmail(data.getEmail());

    if (data.getPassword() != null)
        existing.setPassword(passwordEncoder.encode(data.getPassword()));

    if (data.getRole() != null)
        existing.setRole(data.getRole());

    if (data.getStatus() != null)
        existing.setStatus(data.getStatus());

    return repo.save(existing);
}
}
