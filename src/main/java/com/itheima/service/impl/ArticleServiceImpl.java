package com.itheima.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.itheima.mapper.ArticleMapper;
import com.itheima.pojo.Article;
import com.itheima.pojo.PageBean;
import com.itheima.service.ArticleService;
import com.itheima.utils.ThreadLocalUtil;
import org.hibernate.validator.internal.constraintvalidators.bv.time.futureorpresent.AbstractFutureOrPresentInstantBasedValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    //新增文章
    @Override
    public void add(Article article) {
        //补充属性值
        article.setCreateTime(LocalDateTime.now());
        article.setUpdateTime(LocalDateTime.now());

        //拿ID
        Map<String,Object> o = ThreadLocalUtil.get();
        Integer id =(Integer) o.get("id");
        article.setCreateUser(id);

        articleMapper.add(article);
    }

    //文章列表(条件分页)
    @Override
    public PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state) {
        //1.创建pageben对象
        PageBean<Article> pb=new PageBean<>();
        //2.开启分页查询
        PageHelper.startPage(pageNum,pageSize);

        //3.调用mapper
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer id =(Integer) map.get("id");
        List<Article> as= articleMapper.list(id,categoryId,state);
        //强转
        Page<Article> p=(Page<Article>) as;
        //把数据填充进pageBean
        pb.setTotal(p.getTotal());
        pb.setItems(p.getResult());

        return pb;
    }

    //获取文章详情
    @Override
    public Article seleteById(Integer id) {
        Article article= articleMapper.seleteById(id);
        return article;
    }

    //更新文章
    @Override
    public void updateArticle(Article article) {
        article.setUpdateTime(LocalDateTime.now());
        articleMapper.updateArticle(article);
    }

    //删除文章
    @Override
    public void deleteById(Integer id) {
        articleMapper.deleteById(id);
    }

}
