package com.rca.department_service.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class DeptEmpDto {

    private Long deptId;

    private String deptName;

    private String location;

    private List<EmployeeDto> employeeDtoList;
}
