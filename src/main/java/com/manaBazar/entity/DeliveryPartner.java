package com.manaBazar.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name = "delivery_partner")
public class DeliveryPartner extends Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "delivery_partner_id")
    private Integer deliveryPartnerId;

    @OneToOne
    @JoinColumn(name = "user_id",nullable = false)
    private User user;

    @Column(name = "delivery_partner_name")
    private String deliveryPartnerName;

    @Column(name = "delivery_partner_mobile_number")
    private String deliveryPartnerMobileNumber;

}
