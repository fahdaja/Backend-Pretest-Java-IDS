package com.Transaction.Api.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
public class Product {
    @Id
    private String product_id;
    private String product_name;

    // getter and setter

    public String getProductId() {
        return product_id;
    }
    public void setProductId(String productId) {
        this.product_id = productId;
    }


    public String getProductName() {
        return product_name;
    }
    public void setProductName(String productName) {
        this.product_name = productName;
    }

}
