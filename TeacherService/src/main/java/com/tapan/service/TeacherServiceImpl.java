package com.tapan.service;

import com.tapan.dto.TeacherDto;
import com.tapan.entity.Teacher;
import com.tapan.exception.DataNotFoundException;
import com.tapan.repository.TeacherRepo;
import lombok.AllArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
@AllArgsConstructor
@Service
public class TeacherServiceImpl implements TeacherService{

    private TeacherRepo repo;

    @Override
    public List<Teacher> getAll() {
        List<Teacher> allTeacher = repo.getAllTeacher();
        if(allTeacher.isEmpty())
            throw  new DataNotFoundException("Invalid Url Entered");
        return allTeacher;
    }

    @Override
    public Teacher create(TeacherDto teacherDto) {
        Teacher teacher=Teacher.builder()
                .name(teacherDto.getName())
                .subject(teacherDto.getSubject())
                .mob(teacherDto.getMob())
                .build();
        Teacher teacher1 = repo.createTeacher(teacher);
        if(teacher1==null)
            throw  new DataNotFoundException("This Teacher id "+teacher.getId()+" Record Not Found On Server");
        return teacher1;
    }

    @Override
    @Cacheable(value = "teacher",key = "#id")
    public Teacher getById(String id) {
        Teacher teacher = repo.getByTeacherId(id);
        if(teacher==null)
        {
            throw  new DataNotFoundException("This"+id+"not found on server");
        }
        return teacher;
    }

    @Override
    @CachePut(value = "teacher",key = "#id")
    public Teacher update(String id, TeacherDto teacherDto) {
        Teacher teacher = repo.getByTeacherId(id);
        if(teacher==null)
            throw new DataNotFoundException("Can't update with id"+id+"Not found");
        teacher.setName(teacherDto.getMob());
        teacher.setMob(teacherDto.getMob());
        teacher.setSubject(teacherDto.getSubject());
       return repo.createTeacher(teacher);

    }

    @Override
    @CacheEvict(value = "teacher",key = "#id")
    public void delete(String id) {
        Teacher teacher = repo.getByTeacherId(id);
        if(teacher==null) {
            throw new DataNotFoundException("This id" + id + "Not Found On Server");
        }
        repo.deleteTeacher(id);

    }
}
