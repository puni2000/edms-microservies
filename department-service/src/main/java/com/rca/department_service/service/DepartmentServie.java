package com.rca.department_service.service;

import com.rca.department_service.cients.EmployeeFiegnClient;
import com.rca.department_service.dto.DepartmentDto;
import com.rca.department_service.dto.DeptEmpDto;
import com.rca.department_service.dto.EmployeeDto;
import com.rca.department_service.entity.Department;
import com.rca.department_service.repo.DepartmentRepo;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class DepartmentServie {

    private final DepartmentRepo repo;
    private final ModelMapper modelMapper;
    private final EmployeeFiegnClient employeeFiegnClient;

    public DepartmentServie(DepartmentRepo repo, ModelMapper modelMapper, EmployeeFiegnClient employeeFiegnClient) {
        this.repo = repo;
        this.modelMapper = modelMapper;
        this.employeeFiegnClient = employeeFiegnClient;
    }

    public DepartmentDto createDept(DepartmentDto dto) {
        log.info("Creating depatment.");
        Department dept = repo.save(modelMapper.map(dto, Department.class));

        return modelMapper.map(dept, DepartmentDto.class);
    }

    public DepartmentDto fetchById(Long id) {

        Department dept = repo.findById(id)
                .orElseThrow(()->new RuntimeException("Dept not found with id "+id));

        return modelMapper.map(dept, DepartmentDto.class);
    }

    public Boolean existsById(Long id) {
        return repo.existsById(id);
    }

    @Retry(name = "employeeRetry", fallbackMethod = "findEmpByDeptIdFallback")
    @RateLimiter(name = "employeeRateLimiter", fallbackMethod = "findEmpByDeptIdFallback")
    public DeptEmpDto findEmpByDeptId(Long id) {
        log.info("Calling Employee service.");
        Department dept = repo.findById(id).orElseThrow(()->new RuntimeException("Dept not found."));

        List<EmployeeDto> empList = employeeFiegnClient.findByDeptId(id);

        DeptEmpDto deptEmpDto = DeptEmpDto.builder()
                .deptId(dept.getDeptId())
                .deptName(dept.getDeptName())
                .location(dept.getLocation())
                .employeeDtoList(empList)
                .build();

        return deptEmpDto;
    }

    public String deleteById(Long id) {

        if(repo.existsById(id)){
            repo.deleteById(id);
            return "Dept deleted Successfully";
        }
        else
            throw new RuntimeException("Dept with id not found");


    }

    public DeptEmpDto findEmpByDeptIdFallback(Throwable throwable){
        log.error("Fallback occured due to : {}",throwable.getMessage());
        return DeptEmpDto.builder().build();
    }
}
