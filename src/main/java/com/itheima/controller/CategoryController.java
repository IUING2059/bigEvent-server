package com.itheima.controller;

import com.itheima.pojo.Category;
import com.itheima.pojo.Result;
import com.itheima.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    //新增文章分类
    @PostMapping
    public Result<?> add(@RequestBody @Validated(Category.Add.class) Category category) {
        categoryService.add(category);
        return Result.success();
    }

    //文章分类列表
    @GetMapping
    public Result<List<Category>> list() {
        List<Category> cs = categoryService.list();
        return Result.success(cs);
    }

    //获取文章分类详情
    @GetMapping("/detail")
    public Result<Category>detail(Integer id){
        Category c= categoryService.findById(id);
        if(c==null){
            return Result.error("该文章信息不存在");
        }
        return Result.success(c);
    }

    // 更新文章分类
    @PutMapping
    public Result<?> update(@RequestBody @Validated(Category.Update.class) Category category){
        categoryService.update(category);
        return Result.success();
    }

    //删除文章分类
    @DeleteMapping
    public Result<?>delete(Integer id){
        Category byId = categoryService.findById(id);
        if(byId==null){
            return Result.error("没有这个用户");
        }
        categoryService.deleteById(id);
        return Result.success();
    }
}
