package com.ttknp.springbootcrudonetomany.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Long userId;
    @Column(name = "user_fullname")
    private String userFullname;
    @Column(name = "user_phone")
    private String phone;
    @Column(name = "user_income")
    private Float userIncome;
    // One to Manny // if you don't want insert relation just remove this ,cascade = CascadeType.ALL,
    @OneToMany(cascade = CascadeType.ALL,targetEntity = Product.class)
    @JoinColumn(name = "product_user_id" , referencedColumnName = "user_id",nullable = true)
    private List<Product> products;


    // *** have to custom toString
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer("User{");
        sb.append("userIncome=").append(userIncome);
        sb.append(", phone='").append(phone).append('\'');
        sb.append(", userFullname='").append(userFullname).append('\'');
        sb.append(", userId=").append(userId);
        sb.append('}');
        return sb.toString();
    }
}
