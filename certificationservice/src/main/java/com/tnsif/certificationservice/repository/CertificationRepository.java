package com.tnsif.certificationservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.certificationservice.entity.Certification;

public interface CertificationRepository extends JpaRepository<Certification, Integer> {

}

