package com.ynu.model.entity;  // 这是你自己的包名

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;


@TableName("discussion_reply")
@EqualsAndHashCode(callSuper = true) // 显示调用父类的 equals 和 hashCode 方法
@Data
public class DiscussionReply extends BaseEntity {

//    用户ID 外键-用户表
    private Long userId;

//    帖子id  外键-帖子表
    private Long threadId;

//    回复人 外键-用户表（可空
    private Long replyId;

//    评论内容
    private String content;

//    直接父级ID(顶级评论ID;子级评论ID)  外键-自己（可空
    private Long parentId;

//    顶级评论ID(区分顶级评论和子评论)   外键-自己（可空
    private Long rootCommentId;

//    业务状态：1 评论 2 回复
    private Integer status;

//    评论图片
    private String imageUrls;

    @TableField(exist = false)
    private List<DiscussionReply> replies;

}
