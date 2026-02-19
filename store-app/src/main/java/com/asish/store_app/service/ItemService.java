package com.asish.store_app.service;

import com.asish.store_app.dto.Item.ItemRequestDto;
import com.asish.store_app.dto.Item.ItemResponseDto;
import com.asish.store_app.entity.Item;
import com.asish.store_app.repository.ItemRepo;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static com.asish.store_app.mapper.ItemMapper.toItem;
import static com.asish.store_app.mapper.ItemMapper.toItemResponseDto;

@Service
@Transactional
public class ItemService {

    @Autowired
    ItemRepo itemRepo;

    @Transactional(readOnly = true)
    public List<ItemResponseDto> getItems() {
        List<Item> items = itemRepo.findAll();
        List<ItemResponseDto> itemResponseDtos = new ArrayList<>();

        for(Item item : items)
        {
            itemResponseDtos.add(toItemResponseDto(item));
        }
        return itemResponseDtos;
    }

    public ItemResponseDto addItem(ItemRequestDto requestDto) {
        return toItemResponseDto(itemRepo.save(toItem(requestDto)));
    }

    @Transactional(readOnly = true)
    public ItemResponseDto getItem(long id) {
        Optional<Item> item = itemRepo.findById(id);

        if (item.isEmpty()) {
            throw new EntityNotFoundException("Item not found with id: " + id);
        }

        return toItemResponseDto(item.get());
    }

    public void deleteItem(long id) {
        itemRepo.deleteById(id);
    }
}
