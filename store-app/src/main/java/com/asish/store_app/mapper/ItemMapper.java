package com.asish.store_app.mapper;

import com.asish.store_app.dto.Item.ItemRequestDto;
import com.asish.store_app.dto.Item.ItemResponseDto;
import com.asish.store_app.entity.Item;

public class ItemMapper {

    public static ItemResponseDto toItemResponseDto(Item item) {
        return new ItemResponseDto(
                item.getId(),
                item.getName(),
                item.getPrice(),
                item.getRating(),
                item.getStockQuantity()
        );
    }

    public static Item toItem(ItemRequestDto itemrequestDto)
    {
       Item item = new Item();

       item.setName(itemrequestDto.getName());
       item.setDescription(itemrequestDto.getDescription());
       item.setPrice(itemrequestDto.getPrice());
       item.setStockQuantity(itemrequestDto.getStockQuantity());

       item.setRating((double) 0);
       item.setReviewCount(0);

       return item;
    }
}
