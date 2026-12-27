package com.mustafacinar.exception_management.Controller;

import com.mustafacinar.exception_management.dto.DtoEmployee;
import com.mustafacinar.exception_management.model.RootEntity;

public interface RestEmployeeController {

    public RootEntity<DtoEmployee> findEmployeeById(Long id);
}
