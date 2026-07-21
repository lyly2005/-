package com.zyy.zyyproject.mapper;

import com.zyy.zyyproject.pojo.ChatSession;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 会话数据访问层接口
 * 对应数据库表 chat_session
 */
@Mapper
public interface ChatSessionMapper {

    /**
     * 根据ID查询会话
     * @param id 会话ID
     * @return 会话对象
     */
    @Select("SELECT id, session_name AS sessionName, create_time AS createTime, update_time AS updateTime FROM chat_session WHERE id = #{id}")
    ChatSession selectById(Long id);

    /**
     * 查询所有会话，按更新时间倒序排列
     * @return 会话列表
     */
    @Select("SELECT id, session_name AS sessionName, create_time AS createTime, update_time AS updateTime FROM chat_session ORDER BY update_time DESC")
    List<ChatSession> selectAll();

    /**
     * 插入会话记录
     * @param chatSession 会话对象
     * @return 影响行数
     */
    @Insert("INSERT INTO chat_session (session_name, create_time, update_time) VALUES (#{sessionName}, #{createTime}, #{updateTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ChatSession chatSession);

    /**
     * 更新会话记录
     * @param chatSession 会话对象
     * @return 影响行数
     */
    @Update("UPDATE chat_session SET session_name = #{sessionName}, update_time = #{updateTime} WHERE id = #{id}")
    int update(ChatSession chatSession);

    /**
     * 删除会话记录
     * @param id 会话ID
     * @return 影响行数
     */
    @Delete("DELETE FROM chat_session WHERE id = #{id}")
    int deleteById(Long id);

}