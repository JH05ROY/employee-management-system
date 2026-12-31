package net.javaguides.ems.service.impl;

import lombok.AllArgsConstructor;
import net.javaguides.ems.dto.DepartmentDto;
import net.javaguides.ems.entity.Department;
import net.javaguides.ems.exception.ResourceNotFoundException;
import net.javaguides.ems.mapper.DepartmentMapper;
import net.javaguides.ems.repository.DepartmentRespository;
import net.javaguides.ems.service.DepartmentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class DepartmentServiceImpl implements DepartmentService {

    private DepartmentRespository departmentRespository ;
    @Override
    public DepartmentDto createDepartment(DepartmentDto departmentDto) {
        Department department = DepartmentMapper.mapToDepartment(departmentDto);
        Department savedDepartment = departmentRespository.save(department);
        return DepartmentMapper.mapToDepartmentDto(savedDepartment);
    }

    @Override
    public DepartmentDto getDepartmentById(Long departmentId) {
      Department department = departmentRespository.findById(departmentId).orElseThrow(
               ()-> new ResourceNotFoundException("Department does not exist with a given id :"+ departmentId)
       ) ;

        return DepartmentMapper.mapToDepartmentDto(department);
    }

    @Override
    public List<DepartmentDto> getAllDepartments() {
        List<Department> departments = departmentRespository.findAll();
        return departments.stream().map((department)->DepartmentMapper.mapToDepartmentDto(department)).collect(Collectors.toList());
    }

    @Override
    public DepartmentDto updateDepartment(Long departmentId, DepartmentDto updateDepartment) {
        Department department  = departmentRespository.findById(departmentId).orElseThrow(
                ()-> new ResourceNotFoundException("Department does not Exist with the given id"+ departmentId)
        ) ;
     department.setDepartmentName(updateDepartment.getDepartmentName());
     department.setDepartmentDescription(updateDepartment.getDepartmentDescription());
      Department saveDepartment = departmentRespository.save(department) ;
        return DepartmentMapper.mapToDepartmentDto(saveDepartment) ;
    }

    @Override
    public void deleteDepartment(Long departmentId) {
        departmentRespository.findById(departmentId).orElseThrow(
                ()-> new ResourceNotFoundException("Department does not exist with the given id: "+ departmentId)
        );
        departmentRespository.deleteById(departmentId);
    }

}
