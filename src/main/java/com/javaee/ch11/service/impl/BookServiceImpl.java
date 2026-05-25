package com.javaee.ch11.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.javaee.ch11.entity.Book;
import com.javaee.ch11.mapper.BookMapper;
import com.javaee.ch11.service.BookService;
import com.javaee.ch11.web.dto.queryDto.BookQueryDto;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookServiceImpl extends ServiceImpl<BookMapper, Book> implements BookService {

    @Override
    public List<Book> queryBooks(BookQueryDto queryDto) {
        LambdaQueryWrapper<Book> wrapper = new LambdaQueryWrapper<>();
        if (queryDto != null) {
            wrapper.like(StringUtils.isNotBlank(queryDto.getTitle()), Book::getTitle, queryDto.getTitle())
                    .like(StringUtils.isNotBlank(queryDto.getAuthor()), Book::getAuthor, queryDto.getAuthor())
                    .eq(StringUtils.isNotBlank(queryDto.getIsbn()), Book::getIsbn, queryDto.getIsbn())
                    .like(StringUtils.isNotBlank(queryDto.getPublisher()), Book::getPublisher, queryDto.getPublisher())
                    .ge(queryDto.getYearFrom() != null, Book::getPublicationYear, queryDto.getYearFrom())
                    .le(queryDto.getYearTo() != null, Book::getPublicationYear, queryDto.getYearTo())
                    .eq(queryDto.getCategoryId() != null, Book::getCategoryId, queryDto.getCategoryId())
                    .eq(queryDto.getStatus() != null, Book::getStatus, queryDto.getStatus());
        }
        return list(wrapper);
    }
}
