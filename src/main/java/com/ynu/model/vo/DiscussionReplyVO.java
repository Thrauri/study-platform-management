package com.ynu.model.vo;


import com.ynu.model.entity.DiscussionReply;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class DiscussionReplyVO {

    private Long id;
    private Long threadId;
    private String content;
    private Integer status;
    private Long userId;
    private LocalDateTime createTime;
    private Long parentId;
    private Long rootCommentId;
    private String imageUrls;
    private List<DiscussionReply> replies;

    private String username;
    private String replyname;

}
