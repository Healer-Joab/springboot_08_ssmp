package com.itheima.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.itheima.entity.Student;
import com.itheima.mapper.StudentMapper;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

public interface StudentService extends IService<Student> {

    IPage<Student> getPage(int currentPage, int pageSize);
}
