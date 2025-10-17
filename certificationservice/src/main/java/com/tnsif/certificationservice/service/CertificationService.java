package com.tnsif.certificationservice.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.certificationservice.entity.Certification;
import com.tnsif.certificationservice.repository.CertificationRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class CertificationService {

    @Autowired
    private CertificationRepository repo;

    // Get all certifications
    public List<Certification> listAll() {
        return repo.findAll();
    }

    // Save new certification
    public void save(Certification c) {
        repo.save(c);
    }

    // Get specific certification
    public Certification get(Integer cid) {
        return repo.findById(cid).get();
    }

    // Delete certification
    public void delete(Integer cid) {
        repo.deleteById(cid);
    }

    // Update certification
    public void update(Certification c) {
        repo.save(c);
    }
}
