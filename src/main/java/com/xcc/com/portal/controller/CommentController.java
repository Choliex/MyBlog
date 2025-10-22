package com.xcc.com.portal.controller;

import com.xcc.com.portal.model.Comment;
import com.xcc.com.portal.model.User;
import com.xcc.com.portal.service.ICommentService;
import com.xcc.com.portal.service.impl.CommentSerciveImpl;
import com.xcc.com.portal.vo.CommentVo;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("")
public class CommentController {

    @Autowired
    ICommentService commentService;

    @PostMapping("/comment/{blogId}")
    public Comment insertComment(@PathVariable Integer blogId, String comment, HttpSession session){
        System.out.println(comment+"这是内容");
        User user = (User) session.getAttribute("user");
        CommentVo com = new CommentVo()
                .setComment(comment)
                .setBlogId(blogId)
                .setUserId(user.getId())
                .setNickname(user.getNickname());
        Comment c = commentService.sendComment(com);

        return c;
    }

    @GetMapping("/getDetail/{id}")
    public List<Comment> getDetail(@PathVariable Integer id){

        return commentService.getDetails(id);
    }

}
