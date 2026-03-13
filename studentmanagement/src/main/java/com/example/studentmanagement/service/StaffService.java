package com.example.studentmanagement.service;

import com.example.studentmanagement.repository.StaffRepository;
import com.example.studentmanagement.model.Staff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StaffService {

    @Autowired
    private StaffRepository repository;

    // Create Staff
    public Staff createStaff(Staff staff) {
        return repository.save(staff);
    }

    // Get All Staff
    public List<Staff> getAllStaff() {
        return repository.findAll();
    }

    // Get Staff By ID
    public Optional<Staff> getStaffById(String id) {
        return repository.findById(id);
    }

}