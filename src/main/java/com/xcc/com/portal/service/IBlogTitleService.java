package com.xcc.com.portal.service;

import com.xcc.com.portal.model.BlogTitle;

import java.util.List;
import java.util.Map;

public interface IBlogTitleService {
    void bindTitleAndBlog(String[] titles,Integer blogId);

    Map<String,Integer> getTitleMap();

//    List<BlogTitle> getBlogTitleByTitleId(Integer titleId);
}
