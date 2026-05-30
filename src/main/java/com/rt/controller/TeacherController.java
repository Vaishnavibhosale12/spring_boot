package com.rt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rt.entity.Teacher;
import com.rt.service.TeacherService;

@RestController
@RequestMapping("/teacher")
public class TeacherController {

    @Autowired
    private TeacherService service;

    @PostMapping("/save")
    public Teacher save(@RequestBody Teacher t) {
        return service.save(t);
    }

    @GetMapping("/all")
    public List<Teacher> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Teacher getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PutMapping("/update")
    public Teacher update(@RequestBody Teacher t) {
        return service.update(t);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable int id) {
        service.delete(id);
        return "Deleted successfully";
    }
}