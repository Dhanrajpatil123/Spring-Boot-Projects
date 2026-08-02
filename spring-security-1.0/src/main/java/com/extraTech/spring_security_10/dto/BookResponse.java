package com.extraTech.spring_security_10.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponse {
    private Long id;

    private String title;

    private String author;

    private Double price;

    private String category;

    private Integer quantity;
}
