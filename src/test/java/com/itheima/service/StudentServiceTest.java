package com.itheima.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
public class StudentServiceTest {

    @Autowired
    private StudentService studentService;

    @Test
    void testGetById(){
        System.out.println(studentService.getById(3));
    }

    @Test
    void testSave(){
        Student student = new Student();
        student.setName("张9");
        student.setAge(25);
        student.setGender("男");
        student.setMajor("计算机");
        student.setClassname("2班");
        studentService.save(student);

    }

    @Test
    void testUpdate(){
        Student student = new Student();
        student.setId(5);
        student.setName("张三");
        student.setAge(21);
        student.setGender("男");
        student.setMajor("计算机");
        student.setClassname("2班");
        studentService.updateById(student);

    }

    @Test
    void testDelete(){
        studentService.removeById(6);

    }

    @Test
    void testGetAll(){
        System.out.println(studentService.list());

    }

    @Test
    void testGetPage(){

        IPage<Student> page = new Page<>(2,2);
        studentService.page(page);
        System.out.println(page);

    }
}
