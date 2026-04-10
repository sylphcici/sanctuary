package com.sylph.sanctuary.mapper;

import com.sylph.sanctuary.model.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface UserMapper {
    User login(@Param("username") String username, @Param("password") String password);

    int insert(User user);

    User selectByUserName(@Param("username") String username);

    List<User> getByUserName(@Param("username") String username);

    int deleteById(Integer id);

    User selectById(Integer id);

    int updateById(User user);

    int insertTeacher(User user);

    int updateInfoById(User user);

}
