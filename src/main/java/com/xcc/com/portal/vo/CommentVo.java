package com.xcc.com.portal.vo;

import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class CommentVo {
    private String comment;
    private Integer blogId;
    private String nickname;
    private Integer userId;

}
