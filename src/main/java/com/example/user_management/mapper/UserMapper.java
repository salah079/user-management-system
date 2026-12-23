
package com.example.user_management.mapper;

import com.example.user_management.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    // Display all users
    @Select("SELECT * FROM users")
    List<User> findAll();

    // Find a user by ID
    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Integer id);

    // Add a new user
    @Insert("INSERT INTO users(username, email) VALUES(#{username}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    // Update user information
    @Update("UPDATE users SET username = #{username}, email = #{email} WHERE id = #{id}")
    int update(User user);

    // Delete a user
    @Delete("DELETE FROM users WHERE id = #{id}")
    int delete(Integer id);
}
