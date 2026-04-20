package com.example.bai01_ss09.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.List;
@SuppressWarnings("unchecked")
@Controller
public class CartController {
    @PostMapping("/add-to-cart")
    public String addToCart(@RequestParam("productId") String productId, HttpServletRequest request) {
        // KHÁC: Lấy session từ request
        HttpSession session = request.getSession();
        // KHÁC: Lấy cart từ session thay vì request attribute
        List<String> cart = (List<String>) session.getAttribute("myCart");
        // Nếu chưa có giỏ hàng thì tạo mới
        if (cart == null) {
            cart = new ArrayList<>();
        }
        // Thêm sản phẩm vào giỏ
        cart.add(productId);
        // KHÁC: Lưu vào session (sẽ tồn tại qua nhiều requests)
        session.setAttribute("myCart", cart);
        // Lưu thông báo thành công
        request.setAttribute("message", "Thêm sản phẩm vào giỏ thành công!");
        // Redirect sang checkout - GIỎ HÀNG SẼ CÒN TRONG SESSION!
        return "redirect:/checkout";
    }
    @GetMapping("/checkout")
    public String viewCheckout(HttpServletRequest request, Model model) {
        // KHÁC: Lấy session từ request
        HttpSession session = request.getSession();

        // KHÁC: Lấy cart từ session
        // Lần này sẽ TÌM THẤY cart vì HttpSession tồn tại qua nhiều requests!
        List<String> cart = (List<String>) session.getAttribute("myCart");
        // Kiểm tra xem giỏ hàng có trống không
        if (cart == null || cart.isEmpty()) {
            model.addAttribute("message", "Giỏ hàng của bạn trống!");
            model.addAttribute("cartSize", 0);
        } else {
            model.addAttribute("message", "Bạn có " + cart.size() + " sản phẩm trong giỏ");
            model.addAttribute("cartSize", cart.size());
            model.addAttribute("cart", cart);
        }

        return "checkout-page";
    }
    @PostMapping("/clear-cart")
    public String clearCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        session.removeAttribute("myCart");
        return "redirect:/";
    }
}