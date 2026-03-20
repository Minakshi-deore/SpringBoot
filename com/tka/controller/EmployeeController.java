package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Employee;
import com.tka.service.EmployeeService;

@RestController
public class EmployeeController {
     @Autowired 
	EmployeeService service;
     @PostMapping("/AddEmpData")
     public String insertData(@RequestBody Employee emp) {
    	 String msg =  service.InsertData(emp);
 		return msg;
     }
     
     @PutMapping("/updateEmployee/{id}")
     public String updateData(@RequestBody Employee emp ,@PathVariable int id) {
     String msg = service.UpdateData(emp, id);
     return msg;
     }
     
     @DeleteMapping("/removeEmployee/{id}")
 	public String deleteData(@PathVariable int id) {
 		String msg = service.deleteData(id);
 		return msg;
 	}
     @GetMapping("/fetchEmployeeData")
 	public List<Employee> getAllData() {
 		List<Employee> list = service.getAllData();
 		return list;
 	}
 	@GetMapping("/fetchsingleEmpData")
 	public Employee getSingleData(@RequestParam int empId) {
 		Employee e1 = service.getSingleData(empId);
 		return e1;
 	}
}  
