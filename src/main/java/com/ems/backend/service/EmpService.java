package com.ems.backend.service;

import com.ems.backend.model.Employee;
import com.ems.backend.repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {
    @Autowired
    private EmpRepo repo;

    public List<Employee> getEmp(){
        return repo.findAll();
    }

    public Employee getByEmpId(Long id){
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Employee Not Found"));
    }

    public void addEmp(Employee emp){
        repo.save(emp);
    }

    public void deleteEmp(Long id){
        repo.deleteById(id);
    }

    public void updateEmployee(Long id, Employee emp){
        Employee existingEmp = repo.findById(id).orElse(null);
        if(existingEmp != null){
            existingEmp.setName(emp.getName());
            existingEmp.setEmail(emp.getEmail());
            existingEmp.setPhone(emp.getPhone());
            existingEmp.setDepartment(emp.getDepartment());
            existingEmp.setPosition(emp.getPosition());
            existingEmp.setSalary(emp.getSalary());
            existingEmp.setJoiningDate(emp.getJoiningDate());
            existingEmp.setStatus(emp.getStatus());
            repo.save(existingEmp);
        }else{
            throw new RuntimeException("Employee not found with id: " + id);
        }
    }

}
