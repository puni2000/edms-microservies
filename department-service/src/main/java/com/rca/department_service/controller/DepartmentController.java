package com.rca.department_service.controller;

import com.rca.department_service.dto.DepartmentDto;
import com.rca.department_service.dto.DeptEmpDto;
import com.rca.department_service.service.DepartmentServie;
import jakarta.ws.rs.Path;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/core")
public class DepartmentController {

    private final DepartmentServie service;

    public DepartmentController(DepartmentServie service) {
        this.service = service;
    }

    @PostMapping("/create-dept")
    public DepartmentDto createDept(@RequestBody DepartmentDto dto){
        return service.createDept(dto);
    }

    @GetMapping("/{id}")
    public DepartmentDto fetchById(@PathVariable Long id){
        return service.fetchById(id);
    }

    @GetMapping("/exists/{id}")
    public Boolean existsById(@PathVariable Long id){
        return service.existsById(id);
    }

    @GetMapping("/findEmpByDeptId/{id}")
    public DeptEmpDto findEmpByDeptId(@PathVariable Long id){
        return service.findEmpByDeptId(id);
    }

    @DeleteMapping("/{id}")
    public String deleteDeptById(@PathVariable Long id){
        return service.deleteById(id);
    }
}
