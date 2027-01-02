/**
 * Author : Famara Beyai
 * MatNo : 22616034
 * Role : Car entity
 * Project: Group 2 - Car Rental Service
 */
package com.group2.carrental_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cars")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false, unique = true)
    private String plateNumber;

    @Column(nullable = false)
    private double dailyRate;

    @Column(nullable = false)
    private boolean available = true;
}
