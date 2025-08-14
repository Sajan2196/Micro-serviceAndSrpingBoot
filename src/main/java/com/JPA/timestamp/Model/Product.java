package com.JPA.timestamp.Model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;

@Data
@Table(name = "PRODUCT_TABLE")
@Entity
public class Product {

    @Id
    @Column(name = "PRODUCT_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer pid;

    @Column(name = "PRODUCT_NAME")
    private String pname;

    @Column(name = "PRODUCT_PRICE")
    private Double price;

    @CreationTimestamp
    @Column(name = "CREATED_DATE" , updatable = false)
    private LocalDate createdDate;

    @UpdateTimestamp
    @Column(name = "UPDATED_DATE" , insertable = false)
    private LocalDate updatedDate;


    public Product(int pid, String pname, double price, LocalDate createdDate, LocalDate updatedDate) {
        this.pid = pid;
        this.pname = pname;
        this.price = price;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
    public Product() {}

    public int getPid() {
        return pid;
    }

    public String getPname() {
        return pname;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getCreatedDate() {
        return createdDate;
    }

    public LocalDate getUpdatedDate() {
        return updatedDate;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public void setUpdatedDate(LocalDate updatedDate) {
        this.updatedDate = updatedDate;
    }
}
