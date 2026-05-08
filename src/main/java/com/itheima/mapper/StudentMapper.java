package com.itheima.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.entity.Student;
import org.apache.ibatis.annotations.Mapper;


// 这个注解表示这个接口是一个MyBatis的Mapper接口，
// MyBatis会自动生成对应的SQL语句，不需要手动编写SQL语句。
@Mapper
public interface StudentMapper extends BaseMapper<Student> {

}
