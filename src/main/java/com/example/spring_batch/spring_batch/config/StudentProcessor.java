package com.example.spring_batch.spring_batch.config;

import com.example.spring_batch.spring_batch.model.Student;
import org.springframework.batch.item.ItemProcessor;

public class StudentProcessor implements ItemProcessor<Student, Student> {
    @Override
    public Student process(Student student) throws Exception{
        student.setId(null);
        //здесь могут быть всякие преобразования
        return student;
    }
}
