package com.xcc.com.portal.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@Accessors(chain = true)
public class Blog {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
    private String content;
    private String url;
    private String author;
    private LocalDateTime createtime;
    @TableField("user_id")
    private Integer userId;
    @TableField("user_url")
    private String userUrl;
    @TableField("del_status")
    private Integer delStatus;
    @TableField("class")
    private Integer series;
    @TableField("like_count")
    private Integer likeCount;
    @TableField("comment_count")
    private Integer commentCount;
    private String titles;
}
