package com.ttknp.springbootcrudonetomany.service;

import com.ttknp.springbootcrudonetomany.entity.Product;
import com.ttknp.springbootcrudonetomany.entity.User;
import com.ttknp.springbootcrudonetomany.exception.handler.NotAllowedMethod;
import com.ttknp.springbootcrudonetomany.repository.ProductRepository;
import com.ttknp.springbootcrudonetomany.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
public class UserImplementService implements UserService<User> {

    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Autowired
    public UserImplementService(UserRepository userRepository, ProductRepository productRepository) {
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    private Boolean validate (User user) {
        // Great validate
        Boolean check = null;
        if ((user.getUserFullname().trim().isEmpty())
                || user.getUserIncome() == 0
                || (user.getPhone().trim().isEmpty())
                || (user.getPhone().length() < 10)) {
            check = false;
        }
        else {
                for (int i = 0; i < user.getProducts().size() ; i++) {
                    Product product = user.getProducts().get(i);
                    if ((product.getProductName().trim().isEmpty()) || (product.getProductPrice() == 0) ){
                        check = false;
                        break;
                    }
                    else {
                        log.debug("product = {}", product);
                        check = true;
                    }
                }
        }
        return check;
    }




    @Override
    public User readOnlyUserName(String name) {
        User user = userRepository.readOnlyUserName(name);
        if (user == null) {
            throw new NotAllowedMethod("(Read) In User object fields , There's no such user");
        }
        return user;
    }

    @Override
    public Iterable<User> reads() {
        /*
        List<User> users = new ArrayList<>();
        userRepositories.findAll().forEach(users::add);
        */
        return userRepository.findAll();
    }

    @Override
    public Iterable<User> readsSortIncome() {
        return userRepository.readsSortIncome();
    }

    @Override
    public User create(User obj) {
        if (validate(obj)) {
            // have to set user for insert product_user_id as fk
            for (Product product : obj.getProducts()) {
                product.setUser(obj);
            }
            User user = userRepository.save(obj);
            log.debug("user on create mode = {}", user);
            return user;
        }
        throw new NotAllowedMethod("(Create) In User object fields , Shouldn't be empty value");
    }



    @Override
    public Map<String, User> update(Long id, User obj) {
        Map<String ,User> response = new HashMap<>();
        if (validate(obj)) {
            userRepository.findById(id)
                    .ifPresent(user -> {
                        user.setUserFullname(obj.getUserFullname());
                        user.setUserIncome(obj.getUserIncome());
                        user.setPhone(obj.getPhone());
                        userRepository.save(user);
                        // Note. this way it's bad sql statement
                        for (int i = 0; i < user.getProducts().size(); i++) {
                            Product productNew = obj.getProducts().get(i); // user new
                            Product productOld = user.getProducts().get(i); // user old
                            productRepository.updateProductByName(productNew.getProductPrice() , productNew.getProductName() , productOld.getProductName());
                        }
                        user.setProducts(obj.getProducts());
                        response.put("updated" , user);
                    });
            return response;
        }
        throw new NotAllowedMethod("(Update) In User object fields , Shouldn't be empty value");
    }


    @Override
    public Map<String, User> delete(Long id) {
        Map<String ,User> response = new HashMap<>();
        userRepository.findById(id)
                .ifPresent(user -> {
                    response.put("deleted",user);
                    productRepository.deleteProductsByUserId(user.getUserId());
                    userRepository.delete(user);
                });
        return response;
    }

}
