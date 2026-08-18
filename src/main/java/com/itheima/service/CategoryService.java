package com.itheima.service;

import com.itheima.pojo.Category;

import java.util.List;

public interface CategoryService {

    //删除文章分类
    void deleteById(Integer id);

    //新增文章分类
    void add(Category category);

    //文章分类列表
    List<Category> list();

    //获取文章分类详情
    Category findById(Integer id);

    // 更新文章分类
    void update(Category category);
}
