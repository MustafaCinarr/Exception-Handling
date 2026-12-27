package com.mustafacinar.exception_management.service;

import com.mustafacinar.exception_management.dto.DtoEmployee;
import com.mustafacinar.exception_management.model.Employee;

public interface IEmployeeService {

    public DtoEmployee findEmployeeById(Long id);
}
