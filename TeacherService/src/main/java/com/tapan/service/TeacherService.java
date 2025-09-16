package com.tapan.service;

import com.tapan.dto.TeacherDto;
import com.tapan.entity.Teacher;

import java.util.List;

public interface TeacherService {

    List<Teacher> getAll();
    Teacher create(TeacherDto teacherDto);
    Teacher getById(String id);
    Teacher update(String id,TeacherDto teacherDto);
    void delete(String id);

}
