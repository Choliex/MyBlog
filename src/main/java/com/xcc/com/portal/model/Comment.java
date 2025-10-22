package com.xcc.com.portal.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class Comment {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
    private String content;
    @TableField("user_id")
    private Integer userId;
    private String nickname;
    @TableField("del_status")
    private Integer delStatus;
    private LocalDateTime createtime;
    @TableField("blog_id")
    private Integer blogId;
}
