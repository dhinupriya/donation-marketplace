package com.donationmarketplace.itemservice.repository;

import com.donationmarketplace.itemservice.model.Item;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ItemRepository extends MongoRepository<Item, String> {
    
    Page<Item> findByStatus(String status, Pageable pageable);
    
    Page<Item> findByCategory(String category, Pageable pageable);
    
    Page<Item> findByCategoryAndStatus(String category, String status, Pageable pageable);
    
    Page<Item> findByPostedBy(String postedBy, Pageable pageable);
    
    @Query("{'location': {$regex: ?0, $options: 'i'}}")
    Page<Item> findByLocationContainingIgnoreCase(String location, Pageable pageable);
    
    @Query("{'location': {$regex: ?0, $options: 'i'}, 'status': ?1}")
    Page<Item> findByLocationContainingIgnoreCaseAndStatus(String location, String status, Pageable pageable);
    
    @Query("{'category': ?0, 'location': {$regex: ?1, $options: 'i'}, 'status': ?2}")
    Page<Item> findByCategoryAndLocationContainingIgnoreCaseAndStatus(String category, String location, String status, Pageable pageable);
    
    @Query("{'name': {$regex: ?0, $options: 'i'}, 'status': ?1}")
    Page<Item> findByNameContainingIgnoreCaseAndStatus(String name, String status, Pageable pageable);
    
    @Query("{'description': {$regex: ?0, $options: 'i'}, 'status': ?1}")
    Page<Item> findByDescriptionContainingIgnoreCaseAndStatus(String description, String status, Pageable pageable);
    
    @Query("{'$or': [{'name': {$regex: ?0, $options: 'i'}}, {'description': {$regex: ?0, $options: 'i'}}], 'status': ?1}")
    Page<Item> findByNameOrDescriptionContainingIgnoreCaseAndStatus(String searchTerm, String status, Pageable pageable);
    
    List<Item> findByAvailableUntilBeforeAndStatus(LocalDateTime dateTime, String status);
    
    @Query("{'createdAt': {$gte: ?0}, 'status': ?1}")
    List<Item> findByCreatedAtAfterAndStatus(LocalDateTime dateTime, String status);
    
    @Query("{'$and': [{'category': ?0}, {'status': ?1}, {'availableUntil': {$gte: ?2}}]}")
    List<Item> findByCategoryAndStatusAndAvailableUntilAfter(String category, String status, LocalDateTime dateTime);
} 