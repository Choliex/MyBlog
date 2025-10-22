package com.xcc.com.portal.vo;

import lombok.Data;

import java.util.List;

@Data
public class BlogVo {
    private String content;
    private String url;
    private Integer userId;
    private String userUrl;
    private String author;

    private String[] selectedTitles;
}
