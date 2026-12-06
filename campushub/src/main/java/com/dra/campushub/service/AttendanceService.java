package com.dra.campushub.service;

import com.dra.campushub.entity.Attendance;
import com.dra.campushub.repository.AttendanceRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AttendanceService {
    private final AttendanceRepository repo;

    public AttendanceService(AttendanceRepository repo) {
        this.repo = repo;
    }

    public Attendance save(Attendance attendance) {
        return repo.save(attendance);
    }

    public List<Attendance> findAll() {
        return repo.findAll();
    }

    public Attendance findById(Integer id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}