package com.tapan.repository;

import com.tapan.entity.Teacher;

import java.util.List;

public interface TeacherRepo {

    List<Teacher> getAllTeacher();
    Teacher getByTeacherId(String id);
   Teacher createTeacher(Teacher teacher);
   Teacher updateTeacher(String id,Teacher teacher);
   void deleteTeacher(String id);

}
