package com.example.ecom_project.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Product {
    @Id


    private int id;
    private int quantity;
    private String name;
    private String description;
    private String brand;
    private String category;
    private BigDecimal price;
    private boolean available;
    private String imageName;
    private String imageType;
    @Lob
    private byte[] imageData;


}

