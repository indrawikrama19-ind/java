package com.dra.campushub.controller;

import com.dra.campushub.entity.Registration;
import com.dra.campushub.service.RegistrationService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {
    private final RegistrationService service;

    public RegistrationController(RegistrationService service) {
        this.service = service;
    }

    @PostMapping
    public Registration create(@RequestBody Registration registration) {
        return service.save(registration);
    }

    @GetMapping
    public List<Registration> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Registration detail(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Registration update(@PathVariable Integer id, @RequestBody Registration registration) {
        registration.setRegistrationId(id);
        return service.save(registration);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}