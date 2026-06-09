package com.example.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//@Configuration
//public class PageConfig {
//
//    @Bean
//    public MybatisPlusInterceptor mybatisPlusInterceptor() {
//        MybatisPlusInterceptor interceptor = new MybatisPlusInterceptor();
//
//        // 添加分页插件
//        PaginationInnerInterceptor paginationInterceptor = new PaginationInnerInterceptor();
//
//        // 可选配置
//        paginationInterceptor.setDbType(DbType.MYSQL);     // 数据库类型
//        paginationInterceptor.setOverflow(false);          // 页码溢出后是否处理（true回到首页）
//        paginationInterceptor.setMaxLimit(100L);           // 单页最大限制
//
//        interceptor.addInnerInterceptor(paginationInterceptor);
//        return interceptor;
//    }
//}
