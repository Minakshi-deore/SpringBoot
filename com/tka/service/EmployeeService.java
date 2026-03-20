package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.EmployeeDao;
import com.tka.entity.Employee;

@Service
public class EmployeeService {
	 @Autowired
	 EmployeeDao dao;
	 
	 public String InsertData(Employee emp) {
		 String msg = dao.insertData(emp);
		return msg;
	 }
	 
	 public String UpdateData(Employee emp,int id) {
		 String msg=dao.updateData(emp,id);
		 return msg;
	 }
	 public String deleteData(int id) {
			String msg = dao.deleteData(id);
			return msg;
		}
	 public List<Employee> getAllData() {
			List<Employee> list = dao.getAllData();
			return list;
}
	 public Employee getSingleData(int empid) {
			Employee e1 = dao.getSingleRecord(empid);
			return e1;
}
}