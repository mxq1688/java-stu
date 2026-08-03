package com.example.myjavamavenapp.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.myjavamavenapp.dto.CreateUserRequest;
import com.example.myjavamavenapp.dto.UpdateUserRequest;
import com.example.myjavamavenapp.dto.UserResponse;
import com.example.myjavamavenapp.mapper.UserMapper;
import com.example.myjavamavenapp.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 用户业务逻辑层
 * 负责封装用户相关的业务规则，调用Mapper层访问数据库
 * 入参出参统一用DTO，实体类User仅在Service和Mapper内部使用，不暴露给Controller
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
     * 分页查询用户列表
     * @param pageNum 页码，从1开始
     * @param pageSize 每页条数
     * @return 分页结果，包含总条数、总页数、当前页数据
     */
    public IPage<UserResponse> pageUsers(Integer pageNum, Integer pageSize, String username, String email) {
        Page<User> page = new Page<>(pageNum, pageSize);
        // TODO 这里可以用MP的LambdaQueryWrapper构造条件分页，暂时用全量查询分页做演示
        IPage<User> userPage = userMapper.selectPage(page, null);
        // 转换分页结果里的实体为DTO
        return userPage.convert(this::convertToResponse);
    }

    /**
     * 查询所有用户列表（仅用于少量数据场景，生产环境推荐分页查询）
     * @return 全部用户响应DTO列表
     */
    public List<UserResponse> findAll() {
        // 实体转DTO后返回
        return userMapper.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    /**
     * 根据ID查询单个用户
     * @param id 用户ID
     * @return 用户响应DTO（用Optional包装避免空指针）
     */
    public Optional<UserResponse> findById(Long id) {
        // 调用MyBatis-Plus内置selectById方法，查询不到返回null，手动包装为Optional后转DTO
        return Optional.ofNullable(userMapper.selectById(id))
                .map(this::convertToResponse);
    }

    /**
     * 动态条件查询用户
     * @param username 用户名（模糊匹配，传空或null则忽略该条件）
     * @param email 邮箱（模糊匹配，传空或null则忽略该条件）
     * @return 符合条件的用户响应DTO列表
     */
    public List<UserResponse> findByCriteria(String username, String email) {
        // 实体转DTO后返回
        return userMapper.findByCriteria(username, email).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // ==============================================
    // 写入类方法（增/改/删操作）
    // ==============================================

    /**
     * 新增用户
     * @param request 新增用户请求DTO
     * @return 新增后的用户响应DTO（自动回填生成的主键ID）
     */
    @Transactional(rollbackFor = Exception.class) // 写操作加事务，任何异常都回滚
    public UserResponse create(CreateUserRequest request) {
        User user = new User();
        // 将请求DTO的属性复制到实体
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        // 业务规则：新增时自动设置创建时间、更新时间为当前时间
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        // 调用MyBatis-Plus内置insert方法，插入成功后自动回填自增主键到user对象
        userMapper.insert(user);
        // 转成响应DTO返回
        return convertToResponse(user);
    }

    /**
     * 更新用户信息（全字段更新）
     * @param id 待更新的用户ID
     * @param request 更新用户请求DTO
     * @return 更新后的用户响应DTO（Optional包装，ID不存在则返回空）
     */
    @Transactional(rollbackFor = Exception.class) // 写操作加事务，任何异常都回滚
    public Optional<UserResponse> update(Long id, UpdateUserRequest request) {
        // 先查询用户是否存在，不存在直接返回空Optional
        return Optional.ofNullable(userMapper.selectById(id)).map(user -> {
            // 业务规则：只更新允许修改的字段，不修改创建时间、主键
            user.setUsername(request.getUsername());
            user.setEmail(request.getEmail());
            user.setName(request.getName());
            // 自动更新修改时间
            user.setUpdatedAt(LocalDateTime.now());
            // 调用MyBatis-Plus内置updateById方法，根据主键全字段更新
            userMapper.updateById(user);
            // 转成响应DTO返回
            return convertToResponse(user);
        });
    }

    /**
     * 根据ID删除用户
     * @param id 待删除的用户ID
     * @return 是否删除成功（true=删除成功，false=ID不存在删除失败）
     */
    @Transactional(rollbackFor = Exception.class) // 写操作加事务，任何异常都回滚
    public boolean delete(Long id) {
        // MyBatis-Plus内置deleteById返回受影响行数，>0表示删除成功
        return userMapper.deleteById(id) > 0;
    }

    // ==============================================
    // 内部工具方法
    // ==============================================

    /**
     * 将User实体转换为UserResponse响应DTO
     * @param user 用户实体
     * @return 用户响应DTO
     */
    private UserResponse convertToResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setName(user.getName());
        response.setCreatedAt(user.getCreatedAt());
        response.setUpdatedAt(user.getUpdatedAt());
        return response;
    }
}
