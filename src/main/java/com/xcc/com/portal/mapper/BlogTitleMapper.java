package com.xcc.com.portal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xcc.com.portal.model.BlogTitle;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface BlogTitleMapper extends BaseMapper<BlogTitle> {


//    List<BlogTitle> selectByTitleId(Integer titleId);
}
