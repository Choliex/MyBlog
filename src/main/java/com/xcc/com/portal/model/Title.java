package com.xcc.com.portal.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class Title {
    @TableId(value = "id",type = IdType.AUTO)
    private Integer id;
    private String title;
}
