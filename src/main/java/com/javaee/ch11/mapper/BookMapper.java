package com.javaee.ch11.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.javaee.ch11.entity.Book;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface BookMapper extends BaseMapper<Book> {
}
