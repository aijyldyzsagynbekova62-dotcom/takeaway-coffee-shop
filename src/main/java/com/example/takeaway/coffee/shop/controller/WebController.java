package com.example.takeaway.coffee.shop.controller;

import com.example.takeaway.coffee.shop.model.MenuItem;
import com.example.takeaway.coffee.shop.service.CafeOrderService;
import com.example.takeaway.coffee.shop.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class WebController {

    private final MenuItemService menuItemService;
    private final CafeOrderService cafeOrderService;

    public WebController(
            MenuItemService menuItemService,
            CafeOrderService cafeOrderService) {
        this.menuItemService = menuItemService;
        this.cafeOrderService = cafeOrderService;
    }

    // Страница посетителя с доступными позициями меню
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute(
                "menuItems",
                menuItemService.getAvailableMenuItems()
        );
        return "index";
    }

    // Оформление заказа посетителем
    @PostMapping("/orders")
    public String placeOrder(
            @RequestParam String customerName,
            @RequestParam String phone,
            @RequestParam Long menuItemId,
            @RequestParam int quantity,
            RedirectAttributes redirectAttributes) {

        var order = cafeOrderService.placeOrder(
                customerName,
                phone,
                menuItemId,
                quantity
        );

        redirectAttributes.addFlashAttribute(
                "successMessage",
                "Your order #" + order.getId() + " has been placed."
        );

        return "redirect:/";
    }

    // Список меню для администратора
    @GetMapping("/admin/menu")
    public String adminMenu(Model model) {
        model.addAttribute("menuItems", menuItemService.getAllMenuItems());
        return "admin/menu-list";
    }

    @GetMapping("/admin/menu/new")
    public String newMenuItem(Model model) {
        model.addAttribute("menuItem", new MenuItem());
        return "admin/menu-form";
    }

    @PostMapping("/admin/menu")
    public String addMenuItem(
            @Valid @ModelAttribute("menuItem") MenuItem menuItem,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "admin/menu-form";
        }

        menuItemService.addMenuItem(menuItem);
        return "redirect:/admin/menu";
    }

    @GetMapping("/admin/menu/edit/{id}")
    public String editMenuItem(@PathVariable Long id, Model model) {
        model.addAttribute("menuItem", menuItemService.getMenuItemById(id));
        return "admin/menu-form";
    }

    @PostMapping("/admin/menu/edit/{id}")
    public String updateMenuItem(
            @PathVariable Long id,
            @Valid @ModelAttribute("menuItem") MenuItem menuItem,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "admin/menu-form";
        }

        menuItemService.updateMenuItem(id, menuItem);
        return "redirect:/admin/menu";
    }

    @PostMapping("/admin/menu/delete/{id}")
    public String deleteMenuItem(@PathVariable Long id) {
        menuItemService.deleteMenuItem(id);
        return "redirect:/admin/menu";
    }

    // Список заказов для администратора
    @GetMapping("/admin/orders")
    public String adminOrders(Model model) {
        model.addAttribute("orders", cafeOrderService.getAllOrders());
        model.addAttribute(
                "statuses",
                List.of("NEW", "PREPARING", "READY", "COMPLETED", "CANCELLED")
        );
        return "admin/orders";
    }

    @PostMapping("/admin/orders/{id}/status")
    public String updateOrderStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        cafeOrderService.updateStatus(id, status);
        return "redirect:/admin/orders";
    }
}