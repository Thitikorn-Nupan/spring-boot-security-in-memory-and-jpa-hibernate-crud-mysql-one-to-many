package com.ttknp.springbootcrudonetomany.controller;

import com.ttknp.springbootcrudonetomany.entity.User;
import com.ttknp.springbootcrudonetomany.repository.ProductRepository;
import com.ttknp.springbootcrudonetomany.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api")
public class ControllerUsers {

    private final UserService<User> userService;
    private final ProductRepository productRepository;

    @Autowired
    public ControllerUsers(UserService<User> userService, ProductRepository productRepository) {
        this.userService = userService;
        this.productRepository = productRepository;
    }

    @GetMapping(value = "/reads")
    private ResponseEntity<?> reads() {
        return new ResponseEntity<>(userService.reads() , HttpStatus.OK);
    }

    @GetMapping(value = "/read-only-user-name/{name}")
    private ResponseEntity<?> readOnlyUsers(@PathVariable String name) {
        return new ResponseEntity<>(userService.readOnlyUserName(name) , HttpStatus.OK);
    }

    @GetMapping(value = "/reads-sort-income")
    private ResponseEntity<?> readsSortIncome() {
        return new ResponseEntity<>(userService.readsSortIncome() , HttpStatus.OK);
    }

    @PostMapping(value = "/create")
    private ResponseEntity<?> create(@RequestBody User user) {
        return new ResponseEntity<>(userService.create(user) , HttpStatus.CREATED);
    }

    @PutMapping(value = "/update/{id}")
    private ResponseEntity<?> update(@PathVariable Long id , @RequestBody User user) {
        return new ResponseEntity<>(userService.update(id,user) , HttpStatus.ACCEPTED);
    }

    @DeleteMapping(value = "/delete/{id}")
    private ResponseEntity<?> delete(@PathVariable Long id) {
        return new ResponseEntity<>(userService.delete(id) , HttpStatus.ACCEPTED);
    }

    @DeleteMapping(value = "/delete-product/{productName}")
    private ResponseEntity<?> deleteProduct( @PathVariable String productName) {
        Boolean check = productRepository.deleteProductByProductName(productName) == 1; // if != 1 means not found product name
        return new ResponseEntity<>(check , HttpStatus.ACCEPTED);
    }

    @DeleteMapping(value = "/delete-products-by-price/{price}")
    private ResponseEntity<?> deleteProductsByPrice(@PathVariable Float price) {
        Boolean check = productRepository.deleteProductsByPriceMoreThanPrice(price) >= 1; // it returns row number of row deleted
        return new ResponseEntity<>(check , HttpStatus.ACCEPTED);
    }


}
