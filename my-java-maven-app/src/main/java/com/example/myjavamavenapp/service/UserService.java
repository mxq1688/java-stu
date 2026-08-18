package com.example.myjavamavenapp.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.myjavamavenapp.dto.CreateUserRequest;
import com.example.myjavamavenapp.dto.UpdateUserRequest;
import com.example.myjavamavenapp.dto.UserResponse;
import com.example.myjavamavenapp.mapper.UserMapper;
import com.example.myjavamavenapp.model.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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
     * 分页查询用户列表，支持按用户名、邮箱模糊过滤
     * @param pageNum  页码，从1开始
     * @param pageSize 每页条数
     * @param username 用户名（模糊匹配，传空或null则忽略）
     * @param email    邮箱（模糊匹配，传空或null则忽略）
     * @return 分页结果，包含总条数、总页数、当前页数据
     */
    public IPage<UserResponse> pageUsers(Integer pageNum, Integer pageSize, String username, String email) {
        Page<User> page = new Page<>(pageNum, pageSize);
        // 使用MyBatis-Plus的LambdaQueryWrapper动态构造查询条件
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        // 用户名不为空时，加模糊查询条件
        wrapper.like(StringUtils.hasText(username), User::getUsername, username);
        // 邮箱不为空时，加模糊查询条件
        wrapper.like(StringUtils.hasText(email), User::getEmail, email);
        // 按ID升序排列
        wrapper.orderByAsc(User::getId);
        // 执行分页查询
        IPage<User> userPage = userMapper.selectPage(page, wrapper);
        // 将分页结果中的User实体批量转换为UserResponse DTO
        return userPage.convert(this::convertToResponse);
    }

    /**
     * 方式②：MyBatis-Plus QueryWrapper（字符串字段名，和 Lambda 等价）
     */
    public IPage<UserResponse> pageUsersByQueryWrapper(Integer pageNum, Integer pageSize, String username, String email) {
        Page<User> page = new Page<>(pageNum, pageSize);
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.like(StringUtils.hasText(username), "username", username);
        wrapper.like(StringUtils.hasText(email), "email", email);
        wrapper.orderByAsc("id");
        IPage<User> userPage = userMapper.selectPage(page, wrapper);
        return userPage.convert(this::convertToResponse);
    }

    /**
     * 方式③：纯 MyBatis XML，手动 LIMIT + COUNT，自己组装分页对象
     */
    public IPage<UserResponse> pageUsersByXml(Integer pageNum, Integer pageSize, String username, String email) {
        int offset = (pageNum - 1) * pageSize;
        List<User> records = userMapper.findByCriteriaPage(username, email, offset, pageSize);
        long total = userMapper.countByCriteria(username, email);
        return buildResponsePage(pageNum, pageSize, total, records);
    }

    /**
     * 方式④：MyBatis 注解 SQL，手动 LIMIT + COUNT
     */
    public IPage<UserResponse> pageUsersByAnnotation(Integer pageNum, Integer pageSize, String username, String email) {
        int offset = (pageNum - 1) * pageSize;
        List<User> records = userMapper.findByCriteriaPageByAnnotation(username, email, offset, pageSize);
        long total = userMapper.countByCriteriaByAnnotation(username, email);
        return buildResponsePage(pageNum, pageSize, total, records);
    }

    /**
     * 方式⑤：自定义 XML SQL + MyBatis-Plus 自动分页（复杂 SQL 写 XML，分页交给 MP）
     */
    public IPage<UserResponse> pageUsersByXmlWithMp(Integer pageNum, Integer pageSize, String username, String email) {
        Page<User> page = new Page<>(pageNum, pageSize);
        IPage<User> userPage = userMapper.selectUserPage(page, username, email);
        return userPage.convert(this::convertToResponse);
    }

    /**
     * 根据ID查询单个用户
     * @param id 用户ID
     * @return 用户响应DTO（用Optional包装避免空指针）
     */
    public Optional<UserResponse> findById(Long id) {
        // 方式①：MyBatis-Plus 内置 selectById
        return toOptionalResponse(userMapper.selectById(id));
    }

    /**
     * 方式②：MyBatis-Plus LambdaQueryWrapper + selectOne
     */
    public Optional<UserResponse> findByIdByLambdaWrapper(Long id) {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getId, id);
        return toOptionalResponse(userMapper.selectOne(wrapper));
    }

    /**
     * 方式②变体：MyBatis-Plus QueryWrapper + selectOne（字符串字段名）
     */
    public Optional<UserResponse> findByIdByQueryWrapper(Long id) {
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("id", id);
        return toOptionalResponse(userMapper.selectOne(wrapper));
    }

    /**
     * 方式③：纯 MyBatis XML
     */
    public Optional<UserResponse> findByIdByXml(Long id) {
        return toOptionalResponse(userMapper.findByIdFromXml(id));
    }

    /**
     * 方式④：MyBatis 注解 SQL
     */
    public Optional<UserResponse> findByIdByAnnotation(Long id) {
        return toOptionalResponse(userMapper.findByIdByAnnotation(id));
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

    /**
     * 将可能为 null 的 User 转为 Optional<UserResponse>
     */
    private Optional<UserResponse> toOptionalResponse(User user) {
        return Optional.ofNullable(user).map(this::convertToResponse);
    }

    /**
     * 手动分页时，将查询结果组装为 IPage 响应对象
     */
    private IPage<UserResponse> buildResponsePage(int pageNum, int pageSize, long total, List<User> records) {
        Page<UserResponse> responsePage = new Page<>(pageNum, pageSize, total);
        responsePage.setRecords(records.stream().map(this::convertToResponse).toList());
        return responsePage;
    }
}
