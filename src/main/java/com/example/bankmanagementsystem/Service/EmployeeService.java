package com.example.bankmanagementsystem.Service;


import com.example.bankmanagementsystem.API.ApiException;
import com.example.bankmanagementsystem.Model.Employee;
import com.example.bankmanagementsystem.Model.User;
import com.example.bankmanagementsystem.Repository.EmployeeRepository;
import com.example.bankmanagementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {


    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();



    public void registerEmployee(Employee employee) {
        if (employee == null || employee.getUser() == null) {
            throw new ApiException("invalid payload: employee.user is required");
        }

            User user = employee.getUser();
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new ApiException("password is required");
        }

        employee.getUser().setPassword(encoder.encode(user.getPassword()));

        userRepository.save(user);
        employeeRepository.save(employee);
    }


    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }


    public Employee getEmployeeById(Integer id) {
        Employee e = employeeRepository.findEmployeeById(id);
        if (e == null) throw new ApiException("Employee id not found");
        return e;
    }


    public void updateEmployee(Integer id, Employee employee) {
        Employee old = getEmployeeById(id);

            old.setSalary(employee.getSalary());
            old.setPosition(employee.getPosition());

        employeeRepository.save(old);
    }


    public void deleteEmployee(Integer id) {
        Employee e = getEmployeeById(id);
        employeeRepository.delete(e);
    }
}
