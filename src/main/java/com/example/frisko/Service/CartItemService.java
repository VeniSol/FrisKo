package com.example.frisko.Service;

import com.example.frisko.Entities.CartItem;
import com.example.frisko.Repositories.CartItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartItemService {
    @Autowired
    CartItemRepository cartItemRepository;

    public void save(CartItem cartItem) {
        cartItemRepository.save(cartItem);
    }
}
