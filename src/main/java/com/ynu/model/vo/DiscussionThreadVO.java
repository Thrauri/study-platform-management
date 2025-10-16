package com.ynu.model.vo;


import com.ynu.model.entity.DiscussionReply;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class DiscussionThreadVO {

    private Long id;
    private Long courseId;
    private String content;
    private Long userId;
    private LocalDateTime createTime;
    private String threadTypeCode;
    private String title;
    private List<DiscussionReply> comments;

    private String username;
}
