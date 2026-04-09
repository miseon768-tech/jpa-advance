package com.sparta.jpaadvance.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name = "users")
public class User {
    // OneToOne, OneToMany, ManyToMany - 단방향
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;

//    // 양방향
//    @OneToOne(mappedBy = "user")
//    private Food food;
//
//    public void addFood(Food food) {
//        this.food = food;
//        food.setUser(this);

//    // 양방향
//    @OneToMany(mappedBy = "user")
//    private List<Food> foodList = new ArrayList<>();
//
//    public void addFoodList(Food food) {
//        this.foodList.add(food);
//        food.setUser(this); // 외래 키(연관 관계) 설정

//    @ManyToOne
//    @JoinColumn(name = "food_id", insertable = false, updatable = false)
//    private Food food;
//
//    // N:M - 양방향
//    @ManyToMany(mappedBy = "userList")
//    private List<Food> foodList = new ArrayList<>();
//
//    public void addFoodList(Food food) {
//        this.foodList.add(food);
//        food.getUserList().add(this); // 외래 키(연관 관계) 설정
//    }

    // 중간 테이블(order)
    @OneToMany(mappedBy = "user")
    private List<Order> orderList = new ArrayList<>();

    // 영속성 전이(Cascade)
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.REMOVE})
    private List<Food> foodList = new ArrayList<>();

    public void addFoodList(Food food) {
        this.foodList.add(food);
        food.setUser(this);// 외래 키(연관 관계) 설정
    }
}