package com.dra.campushub.service;

import com.dra.campushub.entity.Registration;
import com.dra.campushub.repository.RegistrationRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RegistrationService {
    private final RegistrationRepository repo;

    public RegistrationService(RegistrationRepository repo) {
        this.repo = repo;
    }

    public Registration save(Registration registration) {
        return repo.save(registration);
    }

    public List<Registration> findAll() {
        return repo.findAll();
    }

    public Registration findById(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}