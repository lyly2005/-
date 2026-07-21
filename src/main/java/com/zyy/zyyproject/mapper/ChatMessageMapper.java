package com.zyy.zyyproject.mapper;

import com.zyy.zyyproject.pojo.ChatMessage;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 消息数据访问层接口
 * 对应数据库表 chat_message
 */
@Mapper
public interface ChatMessageMapper {

    /**
     * 根据ID查询消息
     * @param id 消息ID
     * @return 消息对象
     */
    @Select("SELECT id, session_id AS sessionId, message_type AS messageType, content, create_time AS createTime FROM chat_message WHERE id = #{id}")
    ChatMessage selectById(Long id);

    /**
     * 根据会话ID查询所有消息，按创建时间正序排列
     * @param sessionId 会话ID
     * @return 消息列表
     */
    @Select("SELECT id, session_id AS sessionId, message_type AS messageType, content, create_time AS createTime FROM chat_message WHERE session_id = #{sessionId} ORDER BY create_time ASC")
    List<ChatMessage> selectBySessionId(Long sessionId);

    /**
     * 查询所有消息
     * @return 消息列表
     */
    @Select("SELECT id, session_id AS sessionId, message_type AS messageType, content, create_time AS createTime FROM chat_message ORDER BY create_time ASC")
    List<ChatMessage> selectAll();

    /**
     * 插入消息记录
     * @param chatMessage 消息对象
     * @return 影响行数
     */
    @Insert("INSERT INTO chat_message (session_id, message_type, content, create_time) VALUES (#{sessionId}, #{messageType}, #{content}, #{createTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(ChatMessage chatMessage);

    /**
     * 更新消息记录
     * @param chatMessage 消息对象
     * @return 影响行数
     */
    @Update("UPDATE chat_message SET message_type = #{messageType}, content = #{content}, create_time = #{createTime} WHERE id = #{id}")
    int update(ChatMessage chatMessage);

    /**
     * 删除消息记录
     * @param id 消息ID
     * @return 影响行数
     */
    @Delete("DELETE FROM chat_message WHERE id = #{id}")
    int deleteById(Long id);

    /**
     * 根据会话ID删除所有消息
     * @param sessionId 会话ID
     * @return 影响行数
     */
    @Delete("DELETE FROM chat_message WHERE session_id = #{sessionId}")
    int deleteBySessionId(Long sessionId);

}