package com.javaee.ch11.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.javaee.ch11.entity.Book;
import com.javaee.ch11.web.dto.queryDto.BookQueryDto;

import java.util.List;

public interface BookService extends IService<Book> {
    List<Book> queryBooks(BookQueryDto queryDto);
}
