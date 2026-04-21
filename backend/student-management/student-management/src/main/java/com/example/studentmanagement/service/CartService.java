package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.AppUser;
import com.example.studentmanagement.entity.Book;
import com.example.studentmanagement.entity.CartItem;
import com.example.studentmanagement.repository.CartItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {

    private final CartItemRepository cartItemRepository;

    public CartService(CartItemRepository cartItemRepository) {
        this.cartItemRepository = cartItemRepository;
    }

    public void addToCart(AppUser user, Book book) {
        Optional<CartItem> existing = cartItemRepository.findByUserAndBook(user, book);

        if (existing.isPresent()) {
            CartItem item = existing.get();
            item.setQuantity(item.getQuantity() + 1);
            cartItemRepository.save(item);
        } else {
            CartItem item = new CartItem();
            item.setUser(user);
            item.setBook(book);
            item.setQuantity(1);
            cartItemRepository.save(item);
        }
    }

    public List<CartItem> getUserCart(AppUser user) {
        return cartItemRepository.findByUser(user);
    }

    public void removeItem(Long id) {
        cartItemRepository.deleteById(id);
    }

    public void clearCart(AppUser user) {
        cartItemRepository.deleteByUser(user);
    }

    public double getCartTotal(AppUser user) {
        return getUserCart(user).stream()
                .mapToDouble(item -> item.getBook().getPrice() * item.getQuantity())
                .sum();
    }
}