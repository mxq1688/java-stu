package com.example.myjavamavenapp.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.myjavamavenapp.model.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
// 继承BaseMapper即获得MyBatis-Plus内置的全部基础CRUD方法，无需自己写SQL
public interface UserMapper extends BaseMapper<User> {

    // ==============================================
    // 方式1：MyBatis-Plus 内置方法（无需写任何SQL）
    // ==============================================
    // 继承BaseMapper自动拥有以下常用方法，直接在Service层调用即可：
    // - T selectById(Serializable id)       根据ID查询（替代原来的findById）
    // - int insert(T entity)               新增（替代原来的insert）
    // - int updateById(T entity)           根据ID更新（替代原来的固定update）
    // - int deleteById(Serializable id)    根据ID删除（替代原来的deleteById）
    // - List<T> selectList(Wrapper<T> qw)  条件查询（支持Lambda构造查询条件）
    // 还有分页、批量操作等几十种内置方法...

    // ==============================================
    // 方式2：注解方式写SQL（适合简单固定SQL，无需XML）
    // ==============================================

    /**
     * 查询所有用户
     * 固定简单SQL直接写@Select注解，复用XML里定义的userResultMap字段映射
     */
    @Select("SELECT id, username, email, name, created_at, updated_at FROM `user` ORDER BY id")
    @ResultMap("userResultMap")
    List<User> findAll();

    /**
     * 统计用户总数
     * 简单统计SQL直接写注解
     */
    @Select("SELECT COUNT(*) FROM `user`")
    long countAll();

    /**
     * 简单新增用户（演示用，实际开发用MP内置insert即可）
     * @Options配置返回自增主键
     */
    @Insert("INSERT INTO `user` (username, email, name) VALUES (#{username}, #{email}, #{name})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insertSimple(User user);


    // ==============================================
    // 方式3：XML映射文件写SQL（适合复杂动态SQL，可读性高）
    // ==============================================
    // 以下方法的SQL写在resources/mapper/UserMapper.xml中，方法名和XML里的SQL id一一对应

    /**
     * 动态条件查询：如果传了username/email，就加对应的模糊查询条件，没有传就不加
     * 带<if>/<where>等动态逻辑的SQL，XML写起来比注解拼接清晰太多
     */
    List<User> findByCriteria(@Param("username") String username,
                              @Param("email") String email);

    /**
     * 动态更新：只更新传入的非空字段，空字段不会被修改（避免把没传的字段更新为null）
     * 典型动态SQL场景，XML是最佳实现方式
     */
    int updateSelective(User user);

    /**
     * 方式③：纯 MyBatis XML — 按 ID 查询
     */
    User findByIdFromXml(@Param("id") Long id);

    /**
     * 方式④：MyBatis 注解 SQL — 按 ID 查询
     */
    @Select("""
            SELECT id, username, email, name, created_at, updated_at
            FROM `user`
            WHERE id = #{id}
            """)
    @ResultMap("userResultMap")
    User findByIdByAnnotation(@Param("id") Long id);

    /**
     * 方式③：纯 MyBatis XML 手动分页 — 查当前页数据
     */
    List<User> findByCriteriaPage(@Param("username") String username,
                                  @Param("email") String email,
                                  @Param("offset") int offset,
                                  @Param("limit") int limit);

    /**
     * 方式③：纯 MyBatis XML 手动分页 — 查总条数
     */
    long countByCriteria(@Param("username") String username,
                         @Param("email") String email);

    /**
     * 方式④：MyBatis 注解 SQL 手动分页 — 查当前页数据
     */
    @Select("""
            <script>
            SELECT id, username, email, name, created_at, updated_at
            FROM `user`
            <where>
                <if test="username != null and username != ''">
                    AND username LIKE CONCAT('%', #{username}, '%')
                </if>
                <if test="email != null and email != ''">
                    AND email LIKE CONCAT('%', #{email}, '%')
                </if>
            </where>
            ORDER BY id
            LIMIT #{offset}, #{limit}
            </script>
            """)
    @ResultMap("userResultMap")
    List<User> findByCriteriaPageByAnnotation(@Param("username") String username,
                                              @Param("email") String email,
                                              @Param("offset") int offset,
                                              @Param("limit") int limit);

    /**
     * 方式④：MyBatis 注解 SQL 手动分页 — 查总条数
     */
    @Select("""
            <script>
            SELECT COUNT(*)
            FROM `user`
            <where>
                <if test="username != null and username != ''">
                    AND username LIKE CONCAT('%', #{username}, '%')
                </if>
                <if test="email != null and email != ''">
                    AND email LIKE CONCAT('%', #{email}, '%')
                </if>
            </where>
            </script>
            """)
    long countByCriteriaByAnnotation(@Param("username") String username,
                                     @Param("email") String email);

    /**
     * 方式⑤：自定义 XML SQL + MyBatis-Plus 自动分页
     */
    IPage<User> selectUserPage(IPage<User> page,
                               @Param("username") String username,
                               @Param("email") String email);
}
