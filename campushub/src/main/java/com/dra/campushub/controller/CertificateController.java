package com.dra.campushub.controller;

import com.dra.campushub.entity.Certificate;
import com.dra.campushub.service.CertificateService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {
    private final CertificateService service;

    public CertificateController(CertificateService service) {
        this.service = service;
    }

    @PostMapping
    public Certificate create(@RequestBody Certificate certificate) {
        return service.save(certificate);
    }

    @GetMapping
    public List<Certificate> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Certificate detail(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Certificate update(@PathVariable Integer id, @RequestBody Certificate certificate) {
        certificate.setCertificateId(id);
        return service.save(certificate);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}