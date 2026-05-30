package com.rt.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rt.entity.Teacher;
import com.rt.repository.TeacherRepository;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository repo;

    // SAVE
    public Teacher save(Teacher t) {
        return repo.save(t);
    }

    // GET ALL
    public List<Teacher> getAll() {
        return repo.findAll();
    }

    // GET BY ID
    public Teacher getById(int id) {
        return repo.findById(id).orElse(null);
    }

    // DELETE
    public void delete(int id) {
        repo.deleteById(id);
    }

    // UPDATE (same save method works)
    public Teacher update(Teacher t) {
        return repo.save(t);
    }
}