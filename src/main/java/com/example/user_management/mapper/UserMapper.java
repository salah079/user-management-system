
package com.example.user_management.mapper;

import com.example.user_management.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Select("SELECT * FROM users")
    List<User> findAll();

    @Select("SELECT * FROM users WHERE id = #{id}")
    User findById(Integer id);

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Insert("INSERT INTO users(username, email) VALUES(#{username}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Insert("""
        INSERT INTO users(username, email, password, role)
        VALUES(#{username}, #{email}, #{password}, #{role})
        """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertRegisteredUser(User user);

    @Update("""
        UPDATE users
        SET username = #{username}, email = #{email}
        WHERE id = #{id}
        """)
    int update(User user);

    @Delete("DELETE FROM users WHERE id = #{id}")
    int delete(Integer id);
}
