package com.ust.swiggy.dto;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(
        name = "address_demo", uniqueConstraints = {@UniqueConstraint(columnNames = {"streetId"})})
public class Address {

    @Column(name = "streetId")
    private int streetId;
    @Column(name = "firstName")
    private String firstName;
    @Column(name = "lastName")
    private String lastName;
    @Column(name = "pinCode")
    private int pinCode;
}
