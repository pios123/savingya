package com.savingya2.entity;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("review")
public class Review {

    @TableId(type = IdType.AUTO)
    private Long reviewId;
    private Long orderId;
    private Long reviewerId;
    private Long revieweeId;
    private Long productId;
    private Integer rating;
    private Integer descriptionScore;
    private Integer attitudeScore;
    private Integer communicationScore;
    private String comment;
    private String reviewType;
    private LocalDateTime createdAt;
}
