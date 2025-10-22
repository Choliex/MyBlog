package com.xcc.com.portal.service;

import com.xcc.com.portal.model.Comment;
import com.xcc.com.portal.vo.CommentVo;

import java.util.List;

public interface ICommentService {

    Comment sendComment(CommentVo commentVo);

    List<Comment> getDetails(Integer blogId);
}
