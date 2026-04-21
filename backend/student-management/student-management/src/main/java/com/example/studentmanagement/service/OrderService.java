package com.example.studentmanagement.service;

import com.example.studentmanagement.entity.*;
import com.example.studentmanagement.repository.BookOrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final BookOrderRepository orderRepository;
    private final CartService cartService;
    private final BookService bookService;

    public OrderService(BookOrderRepository orderRepository, CartService cartService, BookService bookService) {
        this.orderRepository = orderRepository;
        this.cartService = cartService;
        this.bookService = bookService;
    }

    public void placeOrder(AppUser user) {
        List<CartItem> cartItems = cartService.getUserCart(user);

        for (CartItem item : cartItems) {
            Book book = item.getBook();

            BookOrder order = new BookOrder();
            order.setUser(user);
            order.setBookTitle(book.getTitle());
            order.setAuthor(book.getAuthor());
            order.setQuantity(item.getQuantity());
            order.setPrice(book.getPrice());
            order.setTotalAmount(book.getPrice() * item.getQuantity());
            order.setStatus("Pending");
            order.setOrderDate(LocalDateTime.now());

            orderRepository.save(order);

            book.setStock(book.getStock() - item.getQuantity());
            bookService.saveBook(book);
        }

        cartService.clearCart(user);
    }

    public List<BookOrder> getUserOrders(AppUser user) {
        return orderRepository.findByUser(user);
    }

    public List<BookOrder> getAllOrders() {
        return orderRepository.findAll();
    }
}