package com.tapan.repository;

import com.tapan.entity.Teacher;
import lombok.AllArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@AllArgsConstructor
@Repository
public class TeacherRepoImpl implements TeacherRepo{

    private MongoTemplate template;
    @Override
    public List<Teacher> getAllTeacher() {
        return template.findAll(Teacher.class);
    }

    @Override
    public Teacher getByTeacherId(String id) {
        return template.findById(id, Teacher.class);
    }

    @Override
    public Teacher createTeacher(Teacher teacher) {
        return template.save(teacher);
    }

    @Override
    public Teacher updateTeacher(String id, Teacher teacher) {
        Teacher teacher1 = template.findById(id, Teacher.class);
        if(teacher1!=null)
        {
            teacher1.setName(teacher.getName());
            teacher1.setMob(teacher.getMob());
            teacher1.setSubject(teacher1.getSubject());
            template.save(teacher1);
                    return teacher1;
        }
        return null;
    }

    @Override
    public void deleteTeacher(String id) {
        Teacher byId = template.findById(id, Teacher.class);
        template.remove(byId);

    }
}
