package com.ordermanagment.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "product")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product {
    @Id
    //@GeneratedValue(strategy = GenerationType.AUTO)

    private Integer productId;

    private String productName;
    @Column
    private String price;
    @Column
    private String quantity;
    @Column
    private String category;
    @Column
    private Boolean deleted;

}
