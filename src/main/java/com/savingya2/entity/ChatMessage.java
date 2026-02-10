package com.savingya2.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("chat_message")
public class ChatMessage {

    @TableId(type = IdType.AUTO)
    private Long messageId;
    private Long sessionId;
    private Long senderId;
    private Long receiverId;
    private String content;
    private String messageType;
    private Integer isRead;
    private LocalDateTime createdAt;
}
