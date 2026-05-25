package com.javaee.ch11.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.javaee.ch11.entity.Book;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
public class BookServiceTest {

    @Autowired
    private BookService bookService;

    @Test
    public void testSave() {
        Book book = new Book();
        book.setTitle("Service测试图书");
        book.setAuthor("李四");
        book.setIsbn("978-7-222-12345-6");
        book.setPrice(new BigDecimal("45.00"));
        boolean result = bookService.save(book);
        Assertions.assertTrue(result);
        Assertions.assertNotNull(book.getBookId());
    }

    @Test
    public void testGetById() {
        Book newBook = new Book();
        newBook.setTitle("Service查询测试图书");
        newBook.setIsbn("978-7-222-22222-2");
        bookService.save(newBook);

        Book book = bookService.getById(newBook.getBookId());
        Assertions.assertNotNull(book);
        Assertions.assertEquals(newBook.getBookId(), book.getBookId());
    }

    @Test
    public void testUpdateById() {
        Book newBook = new Book();
        newBook.setTitle("Service更新测试图书");
        newBook.setIsbn("978-7-222-33333-3");
        newBook.setPrice(new BigDecimal("45.00"));
        bookService.save(newBook);

        Book bookToUpdate = new Book();
        bookToUpdate.setBookId(newBook.getBookId());
        bookToUpdate.setPrice(new BigDecimal("65.00"));
        boolean result = bookService.updateById(bookToUpdate);
        Assertions.assertTrue(result);

        Book updatedBook = bookService.getById(newBook.getBookId());
        Assertions.assertEquals(new BigDecimal("65.00"), updatedBook.getPrice());
    }

    @Test
    public void testList() {
        Book newBook = new Book();
        newBook.setTitle("Service列表测试图书");
        newBook.setIsbn("978-7-222-44444-4");
        bookService.save(newBook);

        List<Book> books = bookService.list();
        Assertions.assertFalse(books.isEmpty());
    }

    @Test
    public void testRemoveById() {
        Book book = new Book();
        book.setTitle("待删除图书2");
        book.setIsbn("978-7-222-99999-9");
        bookService.save(book);

        boolean result = bookService.removeById(book.getBookId());
        Assertions.assertTrue(result);

        Book deletedBook = bookService.getById(book.getBookId());
        Assertions.assertNull(deletedBook);
    }

    @Test
    public void queryBook1() {
        Book newBook = new Book();
        newBook.setTitle("人类简史");
        newBook.setAuthor("张三");
        newBook.setIsbn("978-7-222-55555-5");
        newBook.setPrice(new BigDecimal("45.00"));
        newBook.setPublisher("科学出版社");
        newBook.setPublicationYear(2015);
        newBook.setStatus(1);
        bookService.save(newBook);

        // 1. 书名模糊查询
        QueryWrapper<Book> wrapper1 = new QueryWrapper<>();
        wrapper1.like("title", "人类");
        List<Book> list1 = bookService.list(wrapper1);
        Assertions.assertNotNull(list1);
        Assertions.assertFalse(list1.isEmpty());

        // 2. 作者精确匹配
        QueryWrapper<Book> wrapper2 = new QueryWrapper<>();
        wrapper2.eq("author", "张三");
        List<Book> list2 = bookService.list(wrapper2);
        Assertions.assertNotNull(list2);
        Assertions.assertFalse(list2.isEmpty());

        // 3. 价格区间查询
        QueryWrapper<Book> wrapper3 = new QueryWrapper<>();
        wrapper3.between("price", 30, 60);
        List<Book> list3 = bookService.list(wrapper3);
        Assertions.assertNotNull(list3);
        Assertions.assertFalse(list3.isEmpty());

        // 4. 指定出版社与年份组合查询
        QueryWrapper<Book> wrapper4 = new QueryWrapper<>();
        wrapper4.eq("publisher", "科学出版社").ge("publication_year", 2010);
        List<Book> list4 = bookService.list(wrapper4);
        Assertions.assertNotNull(list4);
        Assertions.assertFalse(list4.isEmpty());

        // 5. 状态筛选
        QueryWrapper<Book> wrapper5 = new QueryWrapper<>();
        wrapper5.eq("status", 1);
        List<Book> list5 = bookService.list(wrapper5);
        Assertions.assertNotNull(list5);
        Assertions.assertFalse(list5.isEmpty());
    }

    @Test
    public void queryBook2() {
        Book newBook = new Book();
        newBook.setTitle("Spring实战");
        newBook.setAuthor("张三");
        newBook.setIsbn("978-7-222-66666-6");
        newBook.setPrice(new BigDecimal("45.00"));
        newBook.setPublisher("科学出版社");
        newBook.setPublicationYear(2020);
        newBook.setStatus(1);
        bookService.save(newBook);

        // 1. 书名模糊查询
        LambdaQueryWrapper<Book> wrapper1 = new LambdaQueryWrapper<>();
        wrapper1.like(Book::getTitle, "Spring");
        List<Book> list1 = bookService.list(wrapper1);
        Assertions.assertNotNull(list1);
        Assertions.assertFalse(list1.isEmpty());

        // 2. 作者精确匹配
        LambdaQueryWrapper<Book> wrapper2 = new LambdaQueryWrapper<>();
        wrapper2.eq(Book::getAuthor, "张三");
        List<Book> list2 = bookService.list(wrapper2);
        Assertions.assertNotNull(list2);
        Assertions.assertFalse(list2.isEmpty());

        // 3. 价格区间查询
        LambdaQueryWrapper<Book> wrapper3 = new LambdaQueryWrapper<>();
        wrapper3.between(Book::getPrice, 30, 60);
        List<Book> list3 = bookService.list(wrapper3);
        Assertions.assertNotNull(list3);
        Assertions.assertFalse(list3.isEmpty());

        // 4. 指定出版社与年份组合查询
        LambdaQueryWrapper<Book> wrapper4 = new LambdaQueryWrapper<>();
        wrapper4.eq(Book::getPublisher, "科学出版社").ge(Book::getPublicationYear, 2010);
        List<Book> list4 = bookService.list(wrapper4);
        Assertions.assertNotNull(list4);
        Assertions.assertFalse(list4.isEmpty());

        // 5. 状态筛选
        LambdaQueryWrapper<Book> wrapper5 = new LambdaQueryWrapper<>();
        wrapper5.eq(Book::getStatus, 1);
        List<Book> list5 = bookService.list(wrapper5);
        Assertions.assertNotNull(list5);
        Assertions.assertFalse(list5.isEmpty());

        // 高级1：组合模糊与区间
        LambdaQueryWrapper<Book> advWrapper1 = new LambdaQueryWrapper<>();
        advWrapper1.like(Book::getTitle, "Spring").between(Book::getPrice, 20, 50);
        List<Book> advList1 = bookService.list(advWrapper1);
        Assertions.assertNotNull(advList1);
        Assertions.assertFalse(advList1.isEmpty());

        // 高级2：排序查询
        LambdaQueryWrapper<Book> advWrapper2 = new LambdaQueryWrapper<>();
        advWrapper2.orderByDesc(Book::getPublicationYear);
        List<Book> advList2 = bookService.list(advWrapper2);
        Assertions.assertNotNull(advList2);
        Assertions.assertFalse(advList2.isEmpty());
    }
}