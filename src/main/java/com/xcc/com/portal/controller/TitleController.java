package com.xcc.com.portal.controller;

import com.xcc.com.portal.model.Title;
import com.xcc.com.portal.service.ITitleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class TitleController {

    @Autowired
    ITitleService titleService;

    @GetMapping("/getTitles")
    public List<Title> getTitles(){
        return titleService.getTitles();
    }
}
