package com.xcc.com.portal.service;

import com.xcc.com.portal.model.Blog;
import com.xcc.com.portal.vo.BlogVo;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IBlogService {
    void sendBlog(BlogVo blogVo);

    List<Blog> getAll();

    void like(Integer id);

    Blog getBlog(Integer blogId);

    void deleteBlogById(Integer id);

    //查热点博客
    List<Blog> getHotBlogs();

    List<Blog> getAllBlogsByTitleId(Integer titleId);
//    void commentCount(Integer blogId);
}
