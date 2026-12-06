package com.dra.campushub.controller;

import com.dra.campushub.entity.Attendance;
import com.dra.campushub.service.AttendanceService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/attendances")
public class AttendanceController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @PostMapping
    public Attendance create(@RequestBody Attendance attendance) {
        return service.save(attendance);
    }

    @GetMapping
    public List<Attendance> list() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Attendance detail(@PathVariable Integer id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Attendance update(@PathVariable Integer id, @RequestBody Attendance attendance) {
        attendance.setAttendanceId(id);
        return service.save(attendance);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}