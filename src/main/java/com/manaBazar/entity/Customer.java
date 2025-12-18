package com.manaBazar.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "customer")
public class Customer extends AuditableEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long customerId;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "customer_first_name", nullable = false)
    private String firstName;

    @Column(name = "customer_middle_name")
    private String middleName;

    @Column(name = "customer_last_name")
    private String lastName;

    @Column(name = "customer_mobile_number", nullable = false)
    private String customerMobileNumber;

    @Column(name = "customer_email")
    private String customerEmail;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerAddress> customerAddresses;

}
