package com.asish.store_app.dto.Item;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class ItemRequestDto {
    private String name;
    private Double price;
    private Integer stockQuantity;
    private String description;

}
