package com.xcc.com.portal.service.impl;

import com.xcc.com.portal.mapper.BlogMapper;
import com.xcc.com.portal.model.Blog;
import com.xcc.com.portal.model.BlogTitle;
import com.xcc.com.portal.service.IBlogService;
import com.xcc.com.portal.service.IBlogTitleService;
import com.xcc.com.portal.vo.BlogVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Slf4j
public class BlogServiceImpl implements IBlogService {

    @Autowired
    BlogMapper blogMapper;

    @Autowired
    IBlogTitleService blogTitleService;

    @Override
    public void sendBlog(BlogVo blogVo) {
        StringBuilder builder = new StringBuilder();
        for (String title :
                blogVo.getSelectedTitles()) {
            builder.append(title).append(",");
        }
        String titles = builder.deleteCharAt(builder.lastIndexOf(",")).toString();
        System.out.println("titles:"+titles);
        Blog blog = new Blog()
                .setId(null)
                .setContent(blogVo.getContent())
                .setUrl(blogVo.getUrl())
                .setDelStatus(0)
                .setLikeCount(0)
                .setSeries(1)//1.博客blog  2.闲物置换idle 3.失物招领lost
                .setUserId(blogVo.getUserId())
                .setUserUrl(blogVo.getUserUrl())
                .setAuthor(blogVo.getAuthor())
                .setCreatetime(LocalDateTime.now())
                .setCommentCount(0)
                .setTitles(titles);
//                .setUserId()
        log.debug("blog:{}",blog);
        int num = blogMapper.insert(blog);
        if (num!=1){
            throw new SecurityException("数据库繁忙!");
        }
        //到BlogTitle插表步骤
        System.out.println("blogId:"+blog.getId());
        blogTitleService.bindTitleAndBlog(blogVo.getSelectedTitles(),blog.getId());

    }

    @Override
    public List<Blog> getAll() {
        return blogMapper.select();
    }

    @Override
    public void like(Integer id) {
       int i = blogMapper.likeById(id);
        System.out.println(i);
       if (i!=1){
           throw new SecurityException("数据库错误!");
       }
    }

    @Override
    public Blog getBlog(Integer blogId) {
        return blogMapper.selectById(blogId);
    }

    @Override
    public void deleteBlogById(Integer id) {
        int num = blogMapper.deleteBlogById(id);
        if (num!=1){
            System.out.println("数据库出错了!");
        }
    }

    @Override
    public List<Blog> getHotBlogs() {
        return blogMapper.getHotBlogs();
    }

    @Override
    public List<Blog> getAllBlogsByTitleId(Integer titleId) {
//        List<BlogTitle> blogTitles = blogTitleService.getBlogTitleByTitleId(titleId);
        return blogMapper.selectByTitleId(titleId);
    }
}
