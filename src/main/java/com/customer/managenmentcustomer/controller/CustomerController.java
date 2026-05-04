package com.customer.managenmentcustomer.controller;

import com.customer.managenmentcustomer.model.Customer;
import com.customer.managenmentcustomer.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService service;

    @GetMapping("/list")
    public String listCustomers(Model model) {
        List<Customer> customers = service.getAllCustomers();
        model.addAttribute("customers", customers);
        return "customer/list"; // Thymeleaf view
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customer/form";
    }

    @PostMapping("/create")
    public String createCustomer(@Valid @ModelAttribute("customer") Customer customer,
                                 BindingResult result, Model model) {
        if (service.isEmailExists(customer.getEmail())) {
            result.rejectValue("email", "error.customer", "Email đã tồn tại");
        }
        if (result.hasErrors()) {
            return "customer/form";
        }
        service.addCustomer(customer);
        return "redirect:/customers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Customer customer = service.getCustomerById(id);
        model.addAttribute("customer", customer);
        return "customer/form";
    }

    @PostMapping("/edit/{id}")
    public String updateCustomer(@PathVariable Long id,
                                 @Valid @ModelAttribute("customer") Customer customer,
                                 BindingResult result, Model model) {
        Customer old = service.getCustomerById(id);
        if (!old.getEmail().equals(customer.getEmail()) && service.isEmailExists(customer.getEmail())) {
            result.rejectValue("email", "error.customer", "Email đã tồn tại");
        }
        if (result.hasErrors()) {
            return "customer/form";
        }
        customer.setId(id);
        service.updateCustomer(customer);
        return "redirect:/customers";
    }

    @GetMapping("/delete/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        service.deleteCustomer(id);
        return "redirect:/customers";
    }

    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        List<Customer> results = service.search(keyword);
        model.addAttribute("customers", results);
        return "customer/list";
    }
}

