package com.ttknp.springbootcrudonetomany.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "products")
public class Product {
    // when delete hibernate it will use primary , select by id too (Pk as String)
    @Id
    @Column(name = "product_name")
    private String productName;
    @Column(name = "product_price")
    private Float productPrice;
    // *** for insert on parent pojo
    @ManyToOne
    @JoinColumn(name = "product_user_id")
    @JsonIgnore // fix loop
    private User user;

    // *** have to custom toString
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("Product{");
        sb.append("productPrice=").append(productPrice);
        sb.append(", productName='").append(productName).append('\'');
        sb.append('}');
        return sb.toString();
    }
}
