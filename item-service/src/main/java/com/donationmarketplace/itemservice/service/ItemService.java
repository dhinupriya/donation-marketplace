package com.donationmarketplace.itemservice.service;

import com.donationmarketplace.itemservice.dto.ItemDto;
import com.donationmarketplace.itemservice.exception.ItemNotFoundException;
import com.donationmarketplace.itemservice.model.Item;
import com.donationmarketplace.itemservice.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ItemService {
    
    @Autowired
    private ItemRepository itemRepository;
    
    public Item createItem(ItemDto itemDto) {
        Item item = new Item();
        item.setName(itemDto.getName());
        item.setDescription(itemDto.getDescription());
        item.setCategory(itemDto.getCategory());
        item.setCondition(itemDto.getCondition());
        item.setLocation(itemDto.getLocation());
        item.setCity(itemDto.getCity());
        item.setState(itemDto.getState());
        item.setZipCode(itemDto.getZipCode());
        item.setPostedBy(itemDto.getPostedBy());
        item.setDonorName(itemDto.getDonorName());
        item.setDonorPhone(itemDto.getDonorPhone());
        item.setDonorEmail(itemDto.getDonorEmail());
        item.setStatus(itemDto.getStatus());
        item.setImages(itemDto.getImages());
        item.setPickupInstructions(itemDto.getPickupInstructions());
        item.setAvailableUntil(itemDto.getAvailableUntil());
        
        return itemRepository.save(item);
    }
    
    public Item getItemById(String itemId) {
        return itemRepository.findById(itemId)
                .orElseThrow(() -> new ItemNotFoundException("Item not found with id: " + itemId));
    }
    
    public Page<Item> getAllItems(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return itemRepository.findByStatus("AVAILABLE", pageable);
    }
    
    public Page<Item> getItemsByCategory(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return itemRepository.findByCategoryAndStatus(category, "AVAILABLE", pageable);
    }
    
    public Page<Item> getItemsByLocation(String location, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return itemRepository.findByLocationContainingIgnoreCaseAndStatus(location, "AVAILABLE", pageable);
    }
    
    public Page<Item> getItemsByCategoryAndLocation(String category, String location, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return itemRepository.findByCategoryAndLocationContainingIgnoreCaseAndStatus(category, location, "AVAILABLE", pageable);
    }
    
    public Page<Item> searchItems(String searchTerm, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return itemRepository.findByNameOrDescriptionContainingIgnoreCaseAndStatus(searchTerm, "AVAILABLE", pageable);
    }
    
    public Page<Item> getItemsByDonor(String donorId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return itemRepository.findByPostedBy(donorId, pageable);
    }
    
    public Item updateItem(String itemId, ItemDto itemDto) {
        Item item = getItemById(itemId);
        
        if (itemDto.getName() != null) {
            item.setName(itemDto.getName());
        }
        if (itemDto.getDescription() != null) {
            item.setDescription(itemDto.getDescription());
        }
        if (itemDto.getCategory() != null) {
            item.setCategory(itemDto.getCategory());
        }
        if (itemDto.getCondition() != null) {
            item.setCondition(itemDto.getCondition());
        }
        if (itemDto.getLocation() != null) {
            item.setLocation(itemDto.getLocation());
        }
        if (itemDto.getCity() != null) {
            item.setCity(itemDto.getCity());
        }
        if (itemDto.getState() != null) {
            item.setState(itemDto.getState());
        }
        if (itemDto.getZipCode() != null) {
            item.setZipCode(itemDto.getZipCode());
        }
        if (itemDto.getDonorName() != null) {
            item.setDonorName(itemDto.getDonorName());
        }
        if (itemDto.getDonorPhone() != null) {
            item.setDonorPhone(itemDto.getDonorPhone());
        }
        if (itemDto.getDonorEmail() != null) {
            item.setDonorEmail(itemDto.getDonorEmail());
        }
        if (itemDto.getStatus() != null) {
            item.setStatus(itemDto.getStatus());
        }
        if (itemDto.getImages() != null) {
            item.setImages(itemDto.getImages());
        }
        if (itemDto.getPickupInstructions() != null) {
            item.setPickupInstructions(itemDto.getPickupInstructions());
        }
        if (itemDto.getAvailableUntil() != null) {
            item.setAvailableUntil(itemDto.getAvailableUntil());
        }
        
        item.setUpdatedAt(LocalDateTime.now());
        
        return itemRepository.save(item);
    }
    
    public Item updateItemStatus(String itemId, String status) {
        Item item = getItemById(itemId);
        item.setStatus(status);
        item.setUpdatedAt(LocalDateTime.now());
        return itemRepository.save(item);
    }
    
    public void deleteItem(String itemId) {
        if (!itemRepository.existsById(itemId)) {
            throw new ItemNotFoundException("Item not found with id: " + itemId);
        }
        itemRepository.deleteById(itemId);
    }
    
    public List<Item> getExpiredItems() {
        return itemRepository.findByAvailableUntilBeforeAndStatus(LocalDateTime.now(), "AVAILABLE");
    }
    
    public List<Item> getRecentItems(LocalDateTime since) {
        return itemRepository.findByCreatedAtAfterAndStatus(since, "AVAILABLE");
    }
    
    public List<Item> getAvailableItemsByCategory(String category) {
        return itemRepository.findByCategoryAndStatusAndAvailableUntilAfter(category, "AVAILABLE", LocalDateTime.now());
    }
    
    public boolean isItemAvailable(String itemId) {
        Optional<Item> itemOpt = itemRepository.findById(itemId);
        if (itemOpt.isPresent()) {
            Item item = itemOpt.get();
            return "AVAILABLE".equals(item.getStatus()) && 
                   (item.getAvailableUntil() == null || item.getAvailableUntil().isAfter(LocalDateTime.now()));
        }
        return false;
    }
} 