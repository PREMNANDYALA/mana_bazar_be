package com.manaBazar.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "stores")
public class Stores extends Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer storeId;

    @Column(name = "store_name")
    private String storeName;

    @Column(name = "store_contact_number")
    private String storeContactNumber;

    @Column(name = "store_email")
    private String storeEmail;

}
