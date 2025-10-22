package com.xcc.com.portal.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xcc.com.portal.exception.ServiceException;
import com.xcc.com.portal.mapper.BlogMapper;
import com.xcc.com.portal.mapper.CommentMapper;
import com.xcc.com.portal.mapper.UserMapper;
import com.xcc.com.portal.model.Comment;
import com.xcc.com.portal.service.ICommentService;
import com.xcc.com.portal.vo.CommentVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.beans.Transient;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CommentSerciveImpl implements ICommentService {

    @Autowired
    CommentMapper commentMapper;

    @Autowired
    BlogMapper blogMapper;

    @Override
    @Transactional//事物的原子性
    public Comment sendComment(CommentVo commentVo) {
        Comment comment = new Comment()
                .setContent(commentVo.getComment())
                .setBlogId(commentVo.getBlogId())
                .setUserId(commentVo.getUserId())
                .setNickname(commentVo.getNickname())
                .setDelStatus(0)
                .setCreatetime(LocalDateTime.now());
        commentMapper.insert(comment);
        System.out.println("BlogId:"+commentVo.getBlogId());
        //给blog表增加comment_count
        int num = blogMapper.commentCount(commentVo.getBlogId());
        System.out.println(num);
        if (num!=1){
            throw new ServiceException("comment_count未插入成功!");
        }
        return comment;
    }

    @Override
    public List<Comment> getDetails(Integer blogId) {
        return commentMapper.getDetails(blogId);
    }
}
