package org.example.session13spring.services;

import org.example.session13spring.dtos.EmployeeDTO;
import java.util.List;

public interface EmployeeService {
    List<EmployeeDTO> getAllEmployees();
}
