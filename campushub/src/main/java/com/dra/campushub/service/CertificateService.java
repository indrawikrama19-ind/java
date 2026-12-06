package com.dra.campushub.service;

import com.dra.campushub.entity.Certificate;
import com.dra.campushub.repository.CertificateRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CertificateService {
    private final CertificateRepository repo;

    public CertificateService(CertificateRepository repo) {
        this.repo = repo;
    }

    public Certificate save(Certificate certificate) {
        return repo.save(certificate);
    }

    public List<Certificate> findAll() {
        return repo.findAll();
    }

    public Certificate findById(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}