package com.tnsif.certificationservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.tnsif.certificationservice.entity.Certification;
import com.tnsif.certificationservice.service.CertificationService;

import jakarta.persistence.NoResultException;

@RestController
@RequestMapping("/certificationservice")
public class CertificationController {

    @Autowired
    private CertificationService service;

    @GetMapping
    public List<Certification> list() {
        return service.listAll();
    }

    @PostMapping
    public void add(@RequestBody Certification c) {
        service.save(c);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Certification> get(@PathVariable Integer id) {
        try {
            Certification c = service.get(id);
            return new ResponseEntity<Certification>(c, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<Certification>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Certification> update(@PathVariable Integer id, @RequestBody Certification updatedC) {
        try {
            Certification existC = service.get(id);
            existC.setC_name(updatedC.getC_name());
            existC.setProvider(updatedC.getProvider());
            existC.setDuration(updatedC.getDuration());
            service.update(existC);
            return new ResponseEntity<Certification>(existC, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<Certification>(HttpStatus.NOT_FOUND);
        }
    }
}
