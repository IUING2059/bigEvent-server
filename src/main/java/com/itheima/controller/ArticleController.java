package com.itheima.controller;

import com.itheima.pojo.Article;
import com.itheima.pojo.PageBean;
import com.itheima.pojo.Result;
import com.itheima.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    //新增文章
    @PostMapping
    public Result<?> add(@RequestBody @Validated Article article) {
        articleService.add(article);
        return Result.success();
    }

    //文章列表(条件分页)
    @GetMapping
    public Result<PageBean<Article>> list(
            Integer pageNum,
            Integer pageSize,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) String state
    ) {
        PageBean<Article> pb= articleService.list(pageNum,pageSize,categoryId,state);
        return Result.success(pb);
    }

    //获取文章详情
    @GetMapping("/detail")
    public Result<Article> detail(Integer id){
        Article article= articleService.seleteById(id);
        if(article==null){
            return Result.error("该文章不存在");
        }
        return Result.success(article);
    }

    //更新文章
    @PutMapping
    public Result<?>updateArticle(@RequestBody Article article){
        Article article1 = articleService.seleteById(article.getId());
        if(article1==null){
            return Result.error("该文章不存在");
        }
        articleService.updateArticle(article);
        return Result.success();
    }

    //删除文章
    @DeleteMapping
    public Result<?>deleteById(Integer id){
        Article article = articleService.seleteById(id);
        if(article==null){
            return Result.error("该文章不存在");
        }
        articleService.deleteById(id);
        return Result.success();
    }
}
