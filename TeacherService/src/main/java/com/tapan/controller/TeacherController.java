package com.tapan.controller;

import com.tapan.dto.TeacherDto;
import com.tapan.entity.Teacher;
import com.tapan.service.TeacherService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teacher")
@AllArgsConstructor
public class TeacherController {

    private TeacherService service;
    @GetMapping("/getAll")
    public ResponseEntity<List<Teacher>> getAll()
    {
        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Teacher> getById(@PathVariable String id)
    {
        return new ResponseEntity<>(service.getById(id),HttpStatus.OK);
    }
    @PostMapping("create")
    public ResponseEntity<Teacher> create(@RequestBody TeacherDto teacherDto)
    {
        Teacher teacher = service.create(teacherDto);
        return new ResponseEntity<>(teacher, HttpStatus.CREATED);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Teacher> update(@PathVariable String id,@RequestBody TeacherDto teacherDto)
    {
        Teacher update = service.update(id, teacherDto);
        return new ResponseEntity<>(update, HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id)
    {
        service.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);

    }


}
