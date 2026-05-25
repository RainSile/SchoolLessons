package com.javaee.ch11.web.api;

import com.javaee.ch11.common.response.ResultVo;
import com.javaee.ch11.entity.Book;
import com.javaee.ch11.service.BookService;
import com.javaee.ch11.web.dto.BookDto;
import com.javaee.ch11.web.dto.queryDto.BookQueryDto;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResultVo<?> add(@RequestBody BookDto bookDto) {
        Book book = new Book();
        BeanUtils.copyProperties(bookDto, book);
        bookService.save(book);
        return ResultVo.ok();
    }

    @PutMapping
    public ResultVo<?> update(@RequestBody BookDto bookDto) {
        Book book = new Book();
        BeanUtils.copyProperties(bookDto, book);
        bookService.updateById(book);
        return ResultVo.ok();
    }

    @DeleteMapping("/{id}")
    public ResultVo<?> delete(@PathVariable Long id) {
        bookService.removeById(id);
        return ResultVo.ok();
    }

    @PostMapping("/search")
    public ResultVo<List<Book>> search(@RequestBody BookQueryDto queryDto) {
        List<Book> books = bookService.queryBooks(queryDto);
        return ResultVo.ok(books);
    }
    
    @GetMapping("/{id}")
    public ResultVo<Book> getById(@PathVariable Long id) {
        Book book = bookService.getById(id);
        return ResultVo.ok(book);
    }
}
