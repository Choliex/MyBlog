package com.xcc.com.portal.service.impl;

import com.xcc.com.portal.mapper.BlogTitleMapper;
import com.xcc.com.portal.mapper.TitleMapper;
import com.xcc.com.portal.model.BlogTitle;
import com.xcc.com.portal.model.Title;
import com.xcc.com.portal.service.IBlogTitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class BlogTitleService implements IBlogTitleService {

    @Autowired
    BlogTitleMapper blogTitleMapper;

    @Autowired
    TitleMapper titleMapper;

    @Override
    public void bindTitleAndBlog(String[] titles, Integer blogId) {
        titleMap = this.getTitleMap();
        System.out.println("titleMap(bindTitleAndBlog):"+titleMap);
        Integer id;
        for (String title:
             titles) {
            id = titleMap.get(title);
            BlogTitle blogTitle = new BlogTitle()
                    .setBlogId(blogId)
                    .setTitleId(id);
            blogTitleMapper.insert(blogTitle);
        }
    }

    private Map<String,Integer> titleMap = new ConcurrentHashMap<>();

    @Override
    public Map<String, Integer> getTitleMap() {
        List<Title> titlesList = titleMapper.selectList(null);
        for (Title t :
                titlesList) {
            titleMap.put(t.getTitle(),t.getId());
        }
        System.out.println("titleMap(getTitleMap):"+titleMap.toString());
        return titleMap;
    }

//    @Override
//    public List<BlogTitle> getBlogTitleByTitleId(Integer titleId) {
//        return blogTitleMapper.selectByTitleId(titleId);
//    }
}
