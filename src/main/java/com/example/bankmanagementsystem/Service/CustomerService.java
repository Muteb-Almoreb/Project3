package com.example.bankmanagementsystem.Service;

import com.example.bankmanagementsystem.API.ApiException;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.CustomerRepository;
import com.example.bankmanagementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();



    public void registerCustomer(Customer customer) {
        if (customer == null || customer.getUser() == null)
            throw new ApiException("invalid payload: customer.user is required");


        User user = customer.getUser();
        customer.getUser().setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);
        customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }



    public Customer getCustomerById(Integer id) {
        Customer c = customerRepository.findCustomerById(id);
        if (c == null) throw new ApiException("Customer id not found");
        return c;
    }


    public void updateCustomer(Integer id, Customer customer) {
        Customer oldCustomer = getCustomerById(id);

        oldCustomer.setPhoneNumber(customer.getPhoneNumber());

        customerRepository.save(oldCustomer);
    }


    public void deleteCustomer(Integer id) {
        Customer customer = getCustomerById(id);
        customerRepository.delete(customer);
    }
}
