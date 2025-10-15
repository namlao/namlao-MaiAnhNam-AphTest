package com.man.product_service.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.man.product_service.entity.Product;

public interface ProductRepository extends JpaRepository<UUID, Product>{

}
