package com.example.studentmanagement.controller;

import com.example.studentmanagement.entity.AppUser;
import com.example.studentmanagement.entity.Book;
import com.example.studentmanagement.service.AppUserService;
import com.example.studentmanagement.service.BookService;
import com.example.studentmanagement.service.CartService;
import com.example.studentmanagement.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ShopController {

    private final BookService bookService;
    private final AppUserService appUserService;
    private final CartService cartService;
    private final OrderService orderService;

    public ShopController(BookService bookService, AppUserService appUserService, CartService cartService, OrderService orderService) {
        this.bookService = bookService;
        this.appUserService = appUserService;
        this.cartService = cartService;
        this.orderService = orderService;
    }

    @GetMapping("/shop")
    public String shop(@RequestParam(value = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("books", bookService.searchBooks(keyword));
        model.addAttribute("keyword", keyword);
        return "shop";
    }

    @GetMapping("/cart/add/{id}")
    public String addToCart(@PathVariable Long id, Authentication authentication) {
        AppUser user = appUserService.findByEmail(authentication.getName());
        Book book = bookService.getBookById(id);
        cartService.addToCart(user, book);
        return "redirect:/cart";
    }

    @GetMapping("/cart")
    public String cart(Authentication authentication, Model model) {
        AppUser user = appUserService.findByEmail(authentication.getName());
        model.addAttribute("cartItems", cartService.getUserCart(user));
        model.addAttribute("total", cartService.getCartTotal(user));
        return "cart";
    }

    @GetMapping("/cart/remove/{id}")
    public String removeCartItem(@PathVariable Long id) {
        cartService.removeItem(id);
        return "redirect:/cart";
    }

    @GetMapping("/checkout")
    public String checkout(Authentication authentication) {
        AppUser user = appUserService.findByEmail(authentication.getName());
        orderService.placeOrder(user);
        return "redirect:/my-orders";
    }

    @GetMapping("/my-orders")
    public String myOrders(Authentication authentication, Model model) {
        AppUser user = appUserService.findByEmail(authentication.getName());
        model.addAttribute("orders", orderService.getUserOrders(user));
        return "my-orders";
    }
}