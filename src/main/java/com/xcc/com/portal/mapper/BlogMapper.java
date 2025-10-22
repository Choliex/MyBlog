package com.xcc.com.portal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xcc.com.portal.model.Blog;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BlogMapper extends BaseMapper<Blog> {
    @Select("select * from blog where del_status = 0 order by createtime desc")
    List<Blog> select();

    @Update("update blog set like_count = like_count+1 where id = #{id}")
    int likeById(Integer id);

    @Update("update blog set comment_count = comment_count+1 where id = #{id}")
    int commentCount(Integer id);

    //删除数据库内容只是改一个删除状态
    @Update("update blog set del_status = 1 where id = #{id}")
    int deleteBlogById(Integer id);

    //按点赞数量降序分页查询50个博客
    @Select("select * from blog order by like_count desc limit 0,50")
    List<Blog> getHotBlogs();

    @Select("select * from blog b join blog_title bt on b.id = bt.blog_id where bt.title_id=#{id};")
    List<Blog> selectByTitleId(Integer titleId);
}
