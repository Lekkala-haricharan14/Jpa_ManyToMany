package com.thehartford.JPAmapping.Services;

import com.thehartford.JPAmapping.Models.Employee;
import com.thehartford.JPAmapping.Repo.EmployeeRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
private final EmployeeRepo employeeRepository;
EmployeeService(EmployeeRepo employeeRepository) {
    this.employeeRepository = employeeRepository;
}
    public Employee addEmployee(Employee emp) {
        return     employeeRepository.save(emp);
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {

        return employeeRepository.findById(id).orElse(null);
    }
}
