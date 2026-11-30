package org.msa.msa5spring.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.msa.msa5spring.entity.Employee;

import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> pagination(@Param("limit") long limit, @Param("offset") long offset);
    Employee findByPk(@Param("empId") Long id);
}
