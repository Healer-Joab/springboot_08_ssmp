package com.itheima.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.itheima.controller.utils.Return;
import com.itheima.entity.Student;
import com.itheima.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public Return getAll() {
        return new Return(true,studentService.list());
    }

    @PostMapping
    public Return save(@RequestBody Student student) throws IOException {
        return new Return(studentService.save(student));
    }

    @DeleteMapping("{id}")
    public Return delete(@PathVariable Integer id) {
        return new Return(studentService.removeById(id));
    }

    @PutMapping
    public Return update(@RequestBody Student student) {
        return new Return(studentService.updateById(student));
    }

    @GetMapping("{id}")
    public Return getById(@PathVariable Integer id) {
        return new Return(true,studentService.getById(id));
    }

    @GetMapping("{currentPage}/{pageSize}")
    public Return getPage(@PathVariable int currentPage, @PathVariable int pageSize) {
        currentPage = Math.max(currentPage, 1);
        pageSize = Math.max(pageSize, 1);

        IPage<Student> page = studentService.getPage(currentPage, pageSize);
        if(page.getPages() > 0 && currentPage > page.getPages()){
            page = studentService.getPage((int) page.getPages(), pageSize);
        }

        return new Return(true,page);
    }


}
