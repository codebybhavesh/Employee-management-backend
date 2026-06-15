package com.ems.backend;

import com.ems.backend.model.Employee;
import com.ems.backend.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/emp")
@CrossOrigin(origins = "http://localhost:5174")
public class EMSController {
    @Autowired
    private EmpService service;

    @GetMapping
    public List<Employee> getEmp(){
        return service.getEmp();
    }

    @GetMapping("/{id}")
    public Employee getEmpById(@PathVariable Long id){
        return service.getByEmpId(id);
    }

    @PostMapping
    public void AddEmployee(@RequestBody Employee employee){
        service.addEmp(employee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmp(@PathVariable Long id){
        service.deleteEmp(id);
    }

    @PutMapping("/{id}")
    public void updateEmp(@PathVariable Long id, @RequestBody Employee emp){
        service.updateEmployee(id,emp);
    }
}
