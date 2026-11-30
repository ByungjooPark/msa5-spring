package org.msa.msa5spring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.msa.msa5spring.entity.Employee;
import org.msa.msa5spring.mapper.EmployeeMapper;
import org.msa.msa5spring.request.EmployeePaginationRequestDTO;
import org.msa.msa5spring.response.GlobalResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/mybatis")
public class MybatisController {
    private final EmployeeMapper employeeMapper;

    @GetMapping("/employees")
    public ResponseEntity<GlobalResponseDTO<List<Employee>>> employeesIndex(@Valid EmployeePaginationRequestDTO employeePaginationRequestDTO) {
        long offset = employeePaginationRequestDTO.limit() * (employeePaginationRequestDTO.page() - 1);

        List<Employee> result = employeeMapper.pagination(employeePaginationRequestDTO.limit(), offset);

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(
                new GlobalResponseDTO<>(
                    "00",
                    "정상 처리",
                    result
                )
            );
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<GlobalResponseDTO<Employee>> show(@PathVariable Long id) {
        Employee result = employeeMapper.findByPk(id);

        return ResponseEntity
            .status(HttpStatus.OK)
            .body(
                new GlobalResponseDTO<>(
                    "00",
                    "정상 처리",
                    result
                )
            );
    }
}
