package com.Transaction.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Transaction.Api.Entity.Product;

public interface ProductRepository extends JpaRepository<Product, String> {}
