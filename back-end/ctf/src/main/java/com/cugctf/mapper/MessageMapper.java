package com.cugctf.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.cugctf.entity.Message;
import com.cugctf.enums.MessageType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;
import java.util.Map;

/**
 * 消息数据访问层
 */
@Mapper
public interface MessageMapper extends BaseMapper<Message> {
    
    /**
     * 根据接收者ID查找消息
     */
    @Select("SELECT * FROM messages WHERE receiver_id = #{receiverId} ORDER BY created_at DESC")
    List<Message> findByReceiverId(@Param("receiverId") Long receiverId);
    
    /**
     * 根据接收者ID和消息类型查找消息
     */
    @Select("SELECT * FROM messages WHERE receiver_id = #{receiverId} AND type = #{type} ORDER BY created_at DESC")
    List<Message> findByReceiverIdAndType(@Param("receiverId") Long receiverId, @Param("type") MessageType type);
    
    /**
     * 查找未读消息数量
     */
    @Select("SELECT COUNT(*) FROM messages WHERE receiver_id = #{receiverId} AND is_read = false")
    int countUnreadByReceiverId(@Param("receiverId") Long receiverId);
    
    /**
     * 标记消息为已读
     */
    @Update("UPDATE messages SET is_read = true WHERE id = #{id}")
    int markAsRead(@Param("id") Long id);
    
    /**
     * 标记用户所有消息为已读
     */
    @Update("UPDATE messages SET is_read = true WHERE receiver_id = #{receiverId}")
    int markAllAsReadByReceiverId(@Param("receiverId") Long receiverId);
    
    /**
     * 获取用户消息列表（包含发送者信息）
     */
    @Select("SELECT m.id, m.sender_id as senderId, u.username as senderName, m.type, m.title, m.content, " +
            "m.is_read as isRead, m.related_id as relatedId, m.created_at as createdAt " +
            "FROM messages m " +
            "LEFT JOIN users u ON m.sender_id = u.id " +
            "WHERE m.receiver_id = #{userId} " +
            "ORDER BY m.created_at DESC")
    List<Map<String, Object>> selectUserMessagesWithSenderInfo(@Param("userId") Long userId);
}
