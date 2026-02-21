package com.rca.employee_service.controller;

import com.rca.employee_service.dto.DepartmentDto;
import com.rca.employee_service.dto.EmpDeptDto;
import com.rca.employee_service.dto.EmployeeDto;
import com.rca.employee_service.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/core")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping("/create-emp")
    public EmployeeDto createEmp(@RequestBody EmployeeDto employeeDto){
        return service.createEmp(employeeDto);
    }

    @GetMapping("/{id}")
    public EmpDeptDto fetchEmpById(@PathVariable Long id){
        return service.fetchEmpById(id);
    }

    @GetMapping("/findByDeptId/{deptId}")
    public List<EmployeeDto> findByDeptId(@PathVariable Long deptId){
        return service.findByDeptId(deptId);
    }
}
