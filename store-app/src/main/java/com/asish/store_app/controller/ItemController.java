package com.asish.store_app.controller;

import com.asish.store_app.annotations.LogExecutionTime;
import com.asish.store_app.dto.Item.ItemRequestDto;
import com.asish.store_app.dto.Item.ItemResponseDto;
import com.asish.store_app.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/items")
public class ItemController {

    @Autowired
    ItemService itemService;

    @GetMapping
    @LogExecutionTime
    public List<ItemResponseDto> getItems() {
        return itemService.getItems();
    }

    @PostMapping
    @LogExecutionTime
    @PreAuthorize("hasRole('ADMIN')")
    public ItemResponseDto addItem(@RequestBody ItemRequestDto requestDto) {
        return itemService.addItem(requestDto);
    }

    @GetMapping("{id}")
    @LogExecutionTime
    public ItemResponseDto getItem(@PathVariable long id){
       return itemService.getItem(id);
    }

    @DeleteMapping("/{id}")
    @LogExecutionTime
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204
    public void deleteItem(@PathVariable long id) {
        itemService.deleteItem(id);
    }


}
