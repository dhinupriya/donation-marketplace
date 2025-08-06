package com.donationmarketplace.itemservice.controller;

import com.donationmarketplace.itemservice.dto.ItemDto;
import com.donationmarketplace.itemservice.exception.ItemNotFoundException;
import com.donationmarketplace.itemservice.model.Item;
import com.donationmarketplace.itemservice.service.ItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@Tag(name = "Item Management", description = "APIs for item creation, retrieval, and management")
public class ItemController {
    
    @Autowired
    private ItemService itemService;
    
    @PostMapping
    @Operation(summary = "Create a new item", description = "Create a new donation item")
    public ResponseEntity<Item> createItem(@Valid @RequestBody ItemDto itemDto) {
        Item createdItem = itemService.createItem(itemDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdItem);
    }
    
    @GetMapping("/{itemId}")
    @Operation(summary = "Get item by ID", description = "Retrieve item information by item ID")
    public ResponseEntity<Item> getItemById(@PathVariable String itemId) {
        try {
            Item item = itemService.getItemById(itemId);
            return ResponseEntity.ok(item);
        } catch (ItemNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping
    @Operation(summary = "Get all available items", description = "Retrieve all available items with pagination")
    public ResponseEntity<Page<Item>> getAllItems(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Item> items = itemService.getAllItems(page, size);
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/category/{category}")
    @Operation(summary = "Get items by category", description = "Retrieve items by category with pagination")
    public ResponseEntity<Page<Item>> getItemsByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Item> items = itemService.getItemsByCategory(category, page, size);
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/location/{location}")
    @Operation(summary = "Get items by location", description = "Retrieve items by location with pagination")
    public ResponseEntity<Page<Item>> getItemsByLocation(
            @PathVariable String location,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Item> items = itemService.getItemsByLocation(location, page, size);
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/search")
    @Operation(summary = "Search items", description = "Search items by name or description")
    public ResponseEntity<Page<Item>> searchItems(
            @RequestParam String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Item> items = itemService.searchItems(q, page, size);
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/donor/{donorId}")
    @Operation(summary = "Get items by donor", description = "Retrieve all items posted by a specific donor")
    public ResponseEntity<Page<Item>> getItemsByDonor(
            @PathVariable String donorId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<Item> items = itemService.getItemsByDonor(donorId, page, size);
        return ResponseEntity.ok(items);
    }
    
    @PutMapping("/{itemId}")
    @Operation(summary = "Update item", description = "Update item information")
    public ResponseEntity<Item> updateItem(@PathVariable String itemId, 
                                         @Valid @RequestBody ItemDto itemDto) {
        try {
            Item updatedItem = itemService.updateItem(itemId, itemDto);
            return ResponseEntity.ok(updatedItem);
        } catch (ItemNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PatchMapping("/{itemId}/status")
    @Operation(summary = "Update item status", description = "Update the status of an item")
    public ResponseEntity<Item> updateItemStatus(@PathVariable String itemId, 
                                               @RequestParam String status) {
        try {
            Item updatedItem = itemService.updateItemStatus(itemId, status);
            return ResponseEntity.ok(updatedItem);
        } catch (ItemNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{itemId}")
    @Operation(summary = "Delete item", description = "Delete an item from the system")
    public ResponseEntity<Void> deleteItem(@PathVariable String itemId) {
        try {
            itemService.deleteItem(itemId);
            return ResponseEntity.noContent().build();
        } catch (ItemNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/expired")
    @Operation(summary = "Get expired items", description = "Retrieve all expired items")
    public ResponseEntity<List<Item>> getExpiredItems() {
        List<Item> items = itemService.getExpiredItems();
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/recent")
    @Operation(summary = "Get recent items", description = "Retrieve recently posted items")
    public ResponseEntity<List<Item>> getRecentItems(@RequestParam String since) {
        // Parse the since parameter as LocalDateTime
        // This is a simplified version - in production, you'd want proper date parsing
        List<Item> items = itemService.getRecentItems(java.time.LocalDateTime.now().minusDays(7));
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/available/{category}")
    @Operation(summary = "Get available items by category", description = "Retrieve available items in a specific category")
    public ResponseEntity<List<Item>> getAvailableItemsByCategory(@PathVariable String category) {
        List<Item> items = itemService.getAvailableItemsByCategory(category);
        return ResponseEntity.ok(items);
    }
    
    @GetMapping("/{itemId}/available")
    @Operation(summary = "Check if item is available", description = "Check if an item is available for pickup")
    public ResponseEntity<Boolean> isItemAvailable(@PathVariable String itemId) {
        boolean isAvailable = itemService.isItemAvailable(itemId);
        return ResponseEntity.ok(isAvailable);
    }
} 