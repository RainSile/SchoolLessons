package com.javaee.ch08.library;


import com.javaee.ch08.response.ResultVo;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;

@Validated
@RestController
@RequestMapping("/api/book")
@Tag(name = "图书管理")
public class BookController {

    @Autowired
    BookDao bookDao;

    /**
     * 获取指定ID的书籍信息。
     *
     * @param id 书籍ID
     * @return 包含书籍对象的ResultVo
     */
    @GetMapping("/{id}")
    public ResultVo<Book> get(@PathVariable long id) {
        Book book = bookDao.getEntityById(id);
        return ResultVo.ok(book);
    }

    /**
     * 添加新书籍。
     *
     * @param book 新书籍对象
     * @return 操作结果的ResultVo
     */
    @PostMapping("/")
    public ResultVo add(@Valid @RequestBody Book book) {
        book.setCreatedTime(new Date());
        book.setUpdatedTime(new Date());
        bookDao.addEntity(book);
        return ResultVo.ok();
    }

    /**
     * 更新书籍信息。
     *
     * @param book 要更新的书籍对象
     * @return 操作结果的ResultVo
     */
    @PutMapping("/")
    public ResultVo update(@Valid @RequestBody Book book) {
        book.setUpdatedTime(new Date());
        bookDao.updateEntity(book);
        return ResultVo.ok();
    }

    /**
     * 删除指定ID的书籍。
     *
     * @param id 书籍ID，不能小于0
     * @return 操作结果的ResultVo
     */
    @DeleteMapping("/{id}")
    public ResultVo delete(@PathVariable @Min(value = 1, message = "不能小于1") long id) {
        bookDao.deleteEntityById(id);
        return ResultVo.ok();
    }

    /**
     * 获取所有书籍列表。
     *
     * @return 包含书籍列表的ResultVo
     */
    @GetMapping("/")
    public ResultVo list() {
        return ResultVo.ok(bookDao.getAllEntities());
    }
}


