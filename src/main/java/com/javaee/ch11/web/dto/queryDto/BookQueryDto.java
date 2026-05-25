package com.javaee.ch11.web.dto.queryDto;


import lombok.Data;

@Data
public class BookQueryDto {
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private Integer yearFrom;
    private Integer yearTo;
    private Long categoryId;
    private Integer status;
}
