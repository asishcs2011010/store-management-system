package com.asish.store_app.dto.Item;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ItemResponseDto {

    private Long id;
    private String name;
    private Double price;
    private Double rating;
    private Integer stockQuantity;
}
