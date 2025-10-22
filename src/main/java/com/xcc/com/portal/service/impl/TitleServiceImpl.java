package com.xcc.com.portal.service.impl;

import com.xcc.com.portal.mapper.TitleMapper;
import com.xcc.com.portal.model.Title;
import com.xcc.com.portal.service.ITitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TitleServiceImpl implements ITitleService {

    @Autowired
    TitleMapper titleMapper;

    @Override
    public List<Title> getTitles() {
        return titleMapper.selectList(null);
    }


}
