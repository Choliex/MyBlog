package com.xcc.com.portal.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
@TableName("blog_title")
public class BlogTitle {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
    @TableField("blog_id")
    private Integer blogId;
    @TableField("title_id")
    private Integer titleId;
}
