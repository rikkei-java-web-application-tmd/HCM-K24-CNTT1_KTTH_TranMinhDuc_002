package com.re.controller;

import com.re.model.Customer;
import com.re.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/")
    public String rootRedirect() {
        return "redirect:/customers";
    }

    @GetMapping("/customers")
    public String listCustomers(@RequestParam(name = "search", defaultValue = "") String search, Model model) {
        model.addAttribute("customers", customerService.searchCustomers(search));
        model.addAttribute("search", search);
        return "customers/list";
    }

    @GetMapping("/customers/add")
    public String showAddForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "customers/detail";
    }

    @GetMapping("/customers/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Customer customer = customerService.findById(id);
        if (customer != null) {
            model.addAttribute("customer", customer);
            return "customers/detail";
        }
        return "redirect:/customers";
    }

    @PostMapping("/customers/save")
    public String saveCustomer(@Valid @ModelAttribute("customer") Customer customer, BindingResult result) {
        if (!customerService.isEmailUnique(customer.getEmail(), customer.getId())) {
            result.rejectValue("email", "error.customer", "Email này đã được khách hàng khác sử dụng");
        }

        if (result.hasErrors()) {
            return "customers/detail";
        }
        customerService.save(customer);
        return "redirect:/customers";
    }

    @GetMapping("/customers/delete/{id}")
    public String deleteCustomer(@PathVariable("id") Long id) {
        customerService.delete(id);
        return "redirect:/customers";
    }
}