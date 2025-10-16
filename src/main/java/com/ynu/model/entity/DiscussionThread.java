package com.ynu.model.entity;  // 这是你自己的包名

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.ynu.common.entity.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;


@TableName("discussion_thread")
@EqualsAndHashCode(callSuper = true) // 显示调用父类的 equals 和 hashCode 方法
@Data
public class DiscussionThread extends BaseEntity {

    private Long courseId;

    private Long userId;

    private String content;

    private String threadTypeCode;

    private String title;

    @TableField(exist = false)
    private List<DiscussionReply> comments;

}
