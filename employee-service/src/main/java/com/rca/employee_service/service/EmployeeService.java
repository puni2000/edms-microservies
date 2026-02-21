package com.rca.employee_service.service;

import com.rca.employee_service.clients.DepartmentFeignClient;
import com.rca.employee_service.dto.DepartmentDto;
import com.rca.employee_service.dto.EmpDeptDto;
import com.rca.employee_service.dto.EmployeeDto;
import com.rca.employee_service.entity.Employee;
import com.rca.employee_service.repo.EmployeeRepo;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepo repo;
    private final ModelMapper modelMapper;
    private DepartmentFeignClient departmentFeignClient;

    public EmployeeService(EmployeeRepo repo, ModelMapper modelMapper,DepartmentFeignClient departmentFeignClient) {
        this.repo = repo;
        this.modelMapper = modelMapper;
        this.departmentFeignClient = departmentFeignClient;
    }

    public EmployeeDto createEmp(EmployeeDto employeeDto) {

        if(!departmentFeignClient.existsById(employeeDto.getDeptId()))
            throw new RuntimeException("Dept with id do not exists "+employeeDto.getDeptId());

        Employee savedEntity = repo.save(modelMapper.map(employeeDto, Employee.class));

        return modelMapper.map(savedEntity,EmployeeDto.class);
    }

    public EmpDeptDto fetchEmpById(Long id) {
        Employee emp =
                repo.findById(id).orElseThrow(()-> new RuntimeException("Employee Not found"));

        DepartmentDto dept =  departmentFeignClient.fetchById(emp.getDeptId());

       EmpDeptDto dto = new EmpDeptDto();
       dto.setEmpId(emp.getEmpId());
       dto.setEmpName(emp.getEmpName());
       dto.setEmail(emp.getEmail());
       dto.setDepartmentDto(dept);

       return dto;
    }

    public List<EmployeeDto> findByDeptId(Long deptId) {
        List<Employee> empList = repo.findByDeptId(deptId);

        if(empList.isEmpty())
            throw new RuntimeException("Employee with dept "+deptId+" not found");

        return empList.stream()
                .map((emp) -> modelMapper.map(emp, EmployeeDto.class))
                .toList();
    }
}
