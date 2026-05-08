package com.itheima.mapper;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@Transactional
public class StudentMapperTest {

    @Autowired
    private StudentMapper studentMapper;

    @Test
    void testGetById() {
        System.out.println(studentMapper.selectById(3));
    }

    @Test
    void testSave() {
        Student student = new Student();
        student.setName("textname");
        student.setAge(20);
        student.setGender("男");
        student.setMajor("textmajor");
        student.setClassname("textclassname");
        studentMapper.insert(student);
    }

    @Test
    void testUpdate() {
        Student student = new Student();
        student.setId(12);
        student.setName("textname1");
        student.setAge(21);
        student.setGender("男");
        student.setMajor("textmajor1");
        student.setClassname("textclassname1");
        studentMapper.updateById(student);
    }

    @Test
    void testDelete() {
        studentMapper.deleteById(12);
    }

    @Test
    void testGetAll() {
        System.out.println(studentMapper.selectList(null));
    }

    @Test
    void testGetPage() {
        IPage page = new Page(1, 2);
        studentMapper.selectPage(page, null);
    }

    @Test
    void testGetBy() {
        String name = "李";
        LambdaQueryWrapper<Student> lqw = new LambdaQueryWrapper<>();
        lqw.like(name != null, Student::getName, name);
        studentMapper.selectList(lqw);
    }


}
