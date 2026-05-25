package com.javaee.ch11.mapper;

import com.javaee.ch11.entity.Book;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
public class BookMapperTest {

    @Autowired
    private BookMapper bookMapper;

    @Test
    public void testInsert() {
        Book book = new Book();
        book.setTitle("测试图书");
        book.setAuthor("张三");
        book.setIsbn("978-7-111-12345-6");
        book.setPrice(new BigDecimal("50.00"));
        book.setPublisher("测试出版社");
        book.setPublicationYear(2023);
        book.setStatus(1);
        int rows = bookMapper.insert(book);
        Assertions.assertEquals(1, rows);
        Assertions.assertNotNull(book.getBookId());
    }

    @Test
    public void testSelectById() {
        Book newBook = new Book();
        newBook.setTitle("测试查询图书");
        newBook.setIsbn("978-7-111-22222-2");
        bookMapper.insert(newBook);

        Book book = bookMapper.selectById(newBook.getBookId());
        Assertions.assertNotNull(book);
        Assertions.assertEquals(newBook.getBookId(), book.getBookId());
    }

    @Test
    public void testSelectList() {
        Book newBook = new Book();
        newBook.setTitle("测试列表图书");
        newBook.setIsbn("978-7-111-33333-3");
        bookMapper.insert(newBook);

        List<Book> books = bookMapper.selectList(null);
        Assertions.assertFalse(books.isEmpty());
    }

    @Test
    public void testUpdateById() {
        Book newBook = new Book();
        newBook.setTitle("测试更新图书");
        newBook.setIsbn("978-7-111-44444-4");
        newBook.setPrice(new BigDecimal("50.00"));
        bookMapper.insert(newBook);

        Book bookToUpdate = new Book();
        bookToUpdate.setBookId(newBook.getBookId());
        bookToUpdate.setPrice(new BigDecimal("60.00"));
        int rows = bookMapper.updateById(bookToUpdate);
        Assertions.assertEquals(1, rows);
        
        Book updatedBook = bookMapper.selectById(newBook.getBookId());
        Assertions.assertEquals(new BigDecimal("60.00"), updatedBook.getPrice());
    }

    @Test
    public void testDeleteById() {
        Book book = new Book();
        book.setTitle("待删除图书");
        book.setIsbn("978-7-111-99999-9");
        bookMapper.insert(book);
        
        int rows = bookMapper.deleteById(book.getBookId());
        Assertions.assertEquals(1, rows);
        
        Book deletedBook = bookMapper.selectById(book.getBookId());
        Assertions.assertNull(deletedBook);
    }
}