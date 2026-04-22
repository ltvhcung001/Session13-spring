package org.example.session13spring.services.impl;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.session13spring.dtos.EmployeeDTO;
import org.example.session13spring.entities.Employee;
import org.example.session13spring.repositories.EmployeeRepository;
import org.example.session13spring.services.EmployeeService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    @PostConstruct
    public void initData() {
        if (employeeRepository.count() == 0) {
            employeeRepository.save(new Employee(null, "Huynh Cung", 15000.0));
            employeeRepository.save(new Employee(null, "Dam Tien Dat", 16000.0));
            employeeRepository.save(new Employee(null, "Bao Huy", 15500.0));
        }
    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(emp -> new EmployeeDTO(emp.getId(), emp.getFullName(), emp.getSalary()))
                .collect(Collectors.toList());
    }
}
