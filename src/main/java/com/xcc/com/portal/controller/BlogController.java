package com.xcc.com.portal.controller;

import com.xcc.com.portal.mapper.TitleMapper;
import com.xcc.com.portal.model.Blog;
import com.xcc.com.portal.model.Option;
import com.xcc.com.portal.model.User;
import com.xcc.com.portal.service.IBlogService;
import com.xcc.com.portal.service.IBlogTitleService;
import com.xcc.com.portal.service.ITitleService;
import com.xcc.com.portal.service.impl.BlogServiceImpl;
import com.xcc.com.portal.vo.BlogVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Enumeration;
import java.util.List;
import java.util.UUID;

@RestController
@Slf4j
@RequestMapping("/v1")
public class BlogController {

    @Autowired
    IBlogService blogService;

    @Autowired
    IBlogTitleService blogTitleService;

    @GetMapping("/getallByTitleId/{titleId}")
    public List<Blog> getAllBlogsByTitleId(@PathVariable Integer titleId){
        return blogService.getAllBlogsByTitleId(titleId);
    }

    @GetMapping("/getHot")
    public List<Blog> getHot(){
        return blogService.getHotBlogs();
    }

    @GetMapping("/del/{id}")
    public void deleteBlogById(@PathVariable Integer id){
        blogService.deleteBlogById(id);
    }

    @GetMapping("/getBlog/{id}")
    public Blog getBlog(@PathVariable Integer id){
        System.out.println("请求Blog信息!");
        return blogService.getBlog(id);
    }

    @GetMapping("/like/{id}")
    public int like(@PathVariable Integer id,HttpSession session){
        String info = (String)session.getAttribute("like"+id);
        if (info==null){
            session.setAttribute("like"+id,"like");
            log.debug("like id:{}",id);
            blogService.like(id);
            return 1;
        }
        return 2;//已经赞过了
    }

    @GetMapping("/getall")
    public List<Blog> getAll(){
        return blogService.getAll();
    }

    @Value("${comm.resource.pics.path}")
    private File picsFile;

    @Value("${comm.resource.host}")
    private String host;

    @PostMapping("/send")
    public void send(BlogVo blogVo, MultipartFile pics, HttpSession session, HttpServletRequest request) throws IOException {
        log.debug(blogVo.getContent());
        System.out.println("selectedTitles:"+blogVo.getSelectedTitles());

            //创建文件名
        String fileName = pics.getOriginalFilename();
        System.out.println("fileName:"+fileName);
        if (!fileName.trim().isEmpty()) {//如果照片存在
            String suffix = fileName.substring(fileName.lastIndexOf("."));
            fileName = UUID.randomUUID() + suffix;
            //创建集体文件夹
            String path = DateTimeFormatter.ofPattern("yyyy/MM/dd").format(LocalDate.now());// 得到2022/2/13
            //先判断picsFile存不存在
            if (!picsFile.exists()) {
                picsFile.mkdirs();//   创建好d:/comm/pics文件夹
            }
            String folder = picsFile + "/" + path;//得到字符d:/comm/pics/2022/2/13
            File folderFile = new File(folder);
            if (!folderFile.exists()) {
                folderFile.mkdirs();
            }
            //创建图片文件
            File file = new File(folderFile, fileName);
            pics.transferTo(file);
            String url = host + "/" + path + "/" + fileName;
            blogVo.setUrl(url);
            log.debug("rul:{}",url);
        }
        User user = (User) session.getAttribute("user");
        log.debug("userId:{}",user.getId());
        blogVo.setUserId(user.getId());
        blogVo.setUserUrl(user.getUrl());
        blogVo.setAuthor(user.getNickname());
        blogService.sendBlog(blogVo);
    }
}
