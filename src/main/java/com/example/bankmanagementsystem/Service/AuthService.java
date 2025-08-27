package com.example.bankmanagementsystem.Service;


import com.example.bankmanagementsystem.API.ApiException;
import com.example.bankmanagementsystem.DTO.CustomerDTO;
import com.example.bankmanagementsystem.Model.Customer;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.CustomerRepository;
import com.example.bankmanagementsystem.Repository.EmployeeRepository;
import com.example.bankmanagementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final CustomerRepository customerRepository;

    private final EmployeeRepository employeeRepository;

    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public void registerCustomer(Customer customer){
        if (customer == null || customer.getUser() == null)
            throw new ApiException("invalid payload: customer.user is required");


        User user = customer.getUser();
        user.setRole("CUSTOMER");
        user.setPassword(encoder.encode(user.getPassword()));


        userRepository.save(user);
        customer.setUser(user);
        customerRepository.save(customer);
    }



    public void registerEmployee(Employee employee){
        if (employee == null || employee.getUser() == null)
            throw new ApiException("invalid payload: employee.user is required");


        User user = employee.getUser();
        user.setRole("EMPLOYEE");
        user.setPassword(encoder.encode(user.getPassword()));


        userRepository.save(user);
        employee.setUser(user);
        employeeRepository.save(employee);
    }




}
