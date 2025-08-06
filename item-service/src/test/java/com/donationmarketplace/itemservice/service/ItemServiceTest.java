package com.donationmarketplace.itemservice.service;

import com.donationmarketplace.itemservice.dto.ItemDto;
import com.donationmarketplace.itemservice.exception.ItemNotFoundException;
import com.donationmarketplace.itemservice.model.Item;
import com.donationmarketplace.itemservice.repository.ItemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ItemServiceTest {

    @Mock
    private ItemRepository itemRepository;

    @InjectMocks
    private ItemService itemService;

    private Item testItem;
    private ItemDto itemDto;

    @BeforeEach
    void setUp() {
        testItem = new Item();
        testItem.setId("1");
        testItem.setName("Test Item");
        testItem.setDescription("Test Description");
        testItem.setCategory("CLOTHES");
        testItem.setCondition("GOOD");
        testItem.setLocation("Test Location");
        testItem.setPostedBy("user1");
        testItem.setStatus("AVAILABLE");
        testItem.setCreatedAt(LocalDateTime.now());

        itemDto = new ItemDto();
        itemDto.setName("New Item");
        itemDto.setDescription("New Description");
        itemDto.setCategory("BOOKS");
        itemDto.setCondition("NEW");
        itemDto.setLocation("New Location");
        itemDto.setPostedBy("user2");
    }

    @Test
    void createItem_Success() {
        // Arrange
        when(itemRepository.save(any(Item.class))).thenReturn(testItem);

        // Act
        Item result = itemService.createItem(itemDto);

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        verify(itemRepository).save(any(Item.class));
    }

    @Test
    void getItemById_Success() {
        // Arrange
        when(itemRepository.findById("1")).thenReturn(Optional.of(testItem));

        // Act
        Item result = itemService.getItemById("1");

        // Assert
        assertNotNull(result);
        assertEquals("1", result.getId());
        assertEquals("Test Item", result.getName());
    }

    @Test
    void getItemById_NotFound() {
        // Arrange
        when(itemRepository.findById("1")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ItemNotFoundException.class, () -> {
            itemService.getItemById("1");
        });
    }

    @Test
    void getAllItems_Success() {
        // Arrange
        List<Item> items = Arrays.asList(testItem);
        Page<Item> page = new PageImpl<>(items);
        when(itemRepository.findByStatus("AVAILABLE", any(Pageable.class))).thenReturn(page);

        // Act
        Page<Item> result = itemService.getAllItems(0, 10);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals("Test Item", result.getContent().get(0).getName());
    }

    @Test
    void getItemsByCategory_Success() {
        // Arrange
        List<Item> items = Arrays.asList(testItem);
        Page<Item> page = new PageImpl<>(items);
        when(itemRepository.findByCategoryAndStatus("CLOTHES", "AVAILABLE", any(Pageable.class))).thenReturn(page);

        // Act
        Page<Item> result = itemService.getItemsByCategory("CLOTHES", 0, 10);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
        assertEquals("CLOTHES", result.getContent().get(0).getCategory());
    }

    @Test
    void searchItems_Success() {
        // Arrange
        List<Item> items = Arrays.asList(testItem);
        Page<Item> page = new PageImpl<>(items);
        when(itemRepository.findByNameOrDescriptionContainingIgnoreCaseAndStatus("test", "AVAILABLE", any(Pageable.class))).thenReturn(page);

        // Act
        Page<Item> result = itemService.searchItems("test", 0, 10);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.getContent().size());
    }

    @Test
    void updateItem_Success() {
        // Arrange
        when(itemRepository.findById("1")).thenReturn(Optional.of(testItem));
        when(itemRepository.save(any(Item.class))).thenReturn(testItem);

        // Act
        Item result = itemService.updateItem("1", itemDto);

        // Assert
        assertNotNull(result);
        verify(itemRepository).save(any(Item.class));
    }

    @Test
    void updateItem_NotFound() {
        // Arrange
        when(itemRepository.findById("1")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ItemNotFoundException.class, () -> {
            itemService.updateItem("1", itemDto);
        });
        verify(itemRepository, never()).save(any(Item.class));
    }

    @Test
    void updateItemStatus_Success() {
        // Arrange
        when(itemRepository.findById("1")).thenReturn(Optional.of(testItem));
        when(itemRepository.save(any(Item.class))).thenReturn(testItem);

        // Act
        Item result = itemService.updateItemStatus("1", "RESERVED");

        // Assert
        assertNotNull(result);
        assertEquals("RESERVED", result.getStatus());
        verify(itemRepository).save(any(Item.class));
    }

    @Test
    void deleteItem_Success() {
        // Arrange
        when(itemRepository.existsById("1")).thenReturn(true);

        // Act
        itemService.deleteItem("1");

        // Assert
        verify(itemRepository).deleteById("1");
    }

    @Test
    void deleteItem_NotFound() {
        // Arrange
        when(itemRepository.existsById("1")).thenReturn(false);

        // Act & Assert
        assertThrows(ItemNotFoundException.class, () -> {
            itemService.deleteItem("1");
        });
        verify(itemRepository, never()).deleteById(anyString());
    }

    @Test
    void getExpiredItems_Success() {
        // Arrange
        List<Item> items = Arrays.asList(testItem);
        when(itemRepository.findByAvailableUntilBeforeAndStatus(any(LocalDateTime.class), "AVAILABLE")).thenReturn(items);

        // Act
        List<Item> result = itemService.getExpiredItems();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void getRecentItems_Success() {
        // Arrange
        List<Item> items = Arrays.asList(testItem);
        when(itemRepository.findByCreatedAtAfterAndStatus(any(LocalDateTime.class), "AVAILABLE")).thenReturn(items);

        // Act
        List<Item> result = itemService.getRecentItems(LocalDateTime.now().minusDays(7));

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }

    @Test
    void isItemAvailable_True() {
        // Arrange
        testItem.setStatus("AVAILABLE");
        testItem.setAvailableUntil(LocalDateTime.now().plusDays(1));
        when(itemRepository.findById("1")).thenReturn(Optional.of(testItem));

        // Act
        boolean result = itemService.isItemAvailable("1");

        // Assert
        assertTrue(result);
    }

    @Test
    void isItemAvailable_False_StatusNotAvailable() {
        // Arrange
        testItem.setStatus("RESERVED");
        when(itemRepository.findById("1")).thenReturn(Optional.of(testItem));

        // Act
        boolean result = itemService.isItemAvailable("1");

        // Assert
        assertFalse(result);
    }

    @Test
    void isItemAvailable_False_Expired() {
        // Arrange
        testItem.setStatus("AVAILABLE");
        testItem.setAvailableUntil(LocalDateTime.now().minusDays(1));
        when(itemRepository.findById("1")).thenReturn(Optional.of(testItem));

        // Act
        boolean result = itemService.isItemAvailable("1");

        // Assert
        assertFalse(result);
    }

    @Test
    void isItemAvailable_False_ItemNotFound() {
        // Arrange
        when(itemRepository.findById("1")).thenReturn(Optional.empty());

        // Act
        boolean result = itemService.isItemAvailable("1");

        // Assert
        assertFalse(result);
    }
} 