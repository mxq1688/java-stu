package com.example.my_java_maven_app.service;

import com.example.my_java_maven_app.mapper.UserMapper;
import com.example.my_java_maven_app.model.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 用户业务逻辑层
 * 负责封装用户相关的业务规则，调用Mapper层访问数据库
 */
@Service
public class UserService {

    /**
     * 数据访问层Mapper，构造器注入（Spring推荐的注入方式）
     */
    private final UserMapper userMapper;

    public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    // ==============================================
    // 查询类方法（读操作）
    // ==============================================

    /**
     * 查询所有用户列表
     * @return 全部用户列表
     */
    public List<User> findAll() {
        return userMapper.findAll();
    }

    /**
     * 根据ID查询单个用户
     * @param id 用户ID
     * @return 用户对象（用Optional包装避免空指针）
     */
    public Optional<User> findById(Long id) {
        // 调用MyBatis-Plus内置selectById方法，查询不到返回null，手动包装为Optional
        return Optional.ofNullable(userMapper.selectById(id));
    }

    /**
     * 动态条件查询用户
     * @param username 用户名（模糊匹配，传空或null则忽略该条件）
     * @param email 邮箱（模糊匹配，传空或null则忽略该条件）
     * @return 符合条件的用户列表
     */
    public List<User> findByCriteria(String username, String email) {
        return userMapper.findByCriteria(username, email);
    }

    // ==============================================
    // 写入类方法（增/改/删操作）
    // ==============================================

    /**
     * 新增用户
     * @param user 待新增的用户信息
     * @return 新增后的用户（自动回填生成的主键ID）
     */
    public User create(User user) {
        // 业务规则：新增时自动设置创建时间、更新时间为当前时间
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        // 调用MyBatis-Plus内置insert方法，插入成功后自动回填自增主键到user对象
        userMapper.insert(user);
        return user;
    }

    /**
     * 更新用户信息（全字段更新）
     * @param id 待更新的用户ID
     * @param userDetails 新的用户信息
     * @return 更新后的用户（Optional包装，ID不存在则返回空）
     */
    public Optional<User> update(Long id, User userDetails) {
        // 先查询用户是否存在，不存在直接返回空Optional
        return Optional.ofNullable(userMapper.selectById(id)).map(user -> {
            // 业务规则：只更新允许修改的字段，不修改创建时间
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            user.setName(userDetails.getName());
            // 自动更新修改时间
            user.setUpdatedAt(LocalDateTime.now());
            // 调用MyBatis-Plus内置updateById方法，根据主键全字段更新
            userMapper.updateById(user);
            return user;
        });
    }

    /**
     * 根据ID删除用户
     * @param id 待删除的用户ID
     * @return 是否删除成功（true=删除成功，false=ID不存在删除失败）
     */
    public boolean delete(Long id) {
        // MyBatis-Plus内置deleteById返回受影响行数，>0表示删除成功
        return userMapper.deleteById(id) > 0;
    }
}
