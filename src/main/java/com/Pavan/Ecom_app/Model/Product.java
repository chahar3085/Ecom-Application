package com.Pavan.Ecom_app.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {
    @Id
    private int id;
    private String name;
    private String desc;
    private String brand;
    private int price;
    private String category;
    private boolean availability;
    private int quantity;
    private Date date;
}
