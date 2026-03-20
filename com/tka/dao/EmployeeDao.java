package com.tka.dao;

import java.util.List;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Employee;
import com.tka.entity.Student;


@Repository
public class EmployeeDao {
	@Autowired
	SessionFactory factory;
	public String insertData(Employee emp) {
		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();
		session.persist(emp);
		session.close();
		tr.commit();
		return "Data is Inserted...!";
	}
	
	public String updateData(Employee emp, int id) {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		Employee e = session.get(Employee.class, id);
		e.setJoinDate(emp.getJoinDate());
		e.setEmpCity(emp.getEmpCity());
		e.setEmpSalary(emp.getEmpSalary());
		session.merge(emp);
		session.close();
		tr.commit();

		return "Data is updated...";

	}
	public String deleteData(int id) {
		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();
		
		Employee emp = session.get(Employee.class, id);
		session.remove(emp);
		session.close();
		tr.commit();
		return "Data is Deleted...";
	}
	public List<Employee> getAllData() {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		String hqlQuery = "from Employee";
		Query<Employee> query = session.createQuery(hqlQuery);
		List<Employee> list = query.getResultList();
		session.close();
		tr.commit();

		return list;

	}
	public Employee getSingleRecord(int empId) {

		Session session = factory.openSession();
		Transaction tr = session.beginTransaction();

		String hqlQuery = "from Employee where empId =: empId";
		Query<Employee> query = session.createQuery(hqlQuery);
		query.setParameter("id", empId);
		Employee e1 = query.getSingleResult();
		session.close();
		tr.commit();

		return e1;

}
}
