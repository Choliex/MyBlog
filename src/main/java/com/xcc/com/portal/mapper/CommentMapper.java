package com.xcc.com.portal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xcc.com.portal.model.Comment;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;

@Repository
public interface CommentMapper extends BaseMapper<Comment> {
    @Select("select * from comment where blog_id=#{blogId}")
    List<Comment> getDetails(Integer blogId);
}
