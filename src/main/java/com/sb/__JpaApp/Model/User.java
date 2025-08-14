package com.sb.__JpaApp.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;

import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "User")
@Data
//@NoArgsConstructor    // Required for JPA
//@AllArgsConstructor   // Required for your usage
public class User {

    @Id
    @Column(name = "User_Id")
    private Integer playerId;

    @Column(name = "User_Name")
    private String name;

    @Column(name = "User_Age")
    private Integer age;

    @Column(name = "User_Cuontry")
    private String cuontry; // spelling kept same as in DB


    public User(Integer playerId, String name, Integer age, String cuontry) {
        this.playerId = playerId;
        this.name = name;
        this.age = age;
        this.cuontry = cuontry;
        System.out.println("Constructor called!");
    }
    public User(){

    }
    public String toString() {
        return "User{" +
                "userId=" + playerId +
                ", userName='" + name + '\'' +
                ", userAge=" + age +
                ", userCuontry='" + cuontry + '\'' +
                '}';
    }

}