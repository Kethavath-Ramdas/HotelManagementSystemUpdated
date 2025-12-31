package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.qsp.HotelManagementSystem.dao.Employedao;
import com.qsp.HotelManagementSystem.dto.Customer;
import com.qsp.HotelManagementSystem.dto.Employe;
import com.qsp.HotelManagementSystem.exception.EmployeNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class EmployeService {
	@Autowired
	Employedao employedao;
	@Autowired
	ResponseStructure<Employe> responseStructure;
	@Autowired
	ResponseStructure1<Employe> responseStructure1;
	public ResponseEntity< ResponseStructure<Employe>> saveEmploye(Employe employe)
	{
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(employedao.saveEmploye(employe));
		return new ResponseEntity<ResponseStructure<Employe>>(responseStructure, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Customer>> fetchByEmployId(int employeid) {
		Employe employe=employedao.fetchByEmployId(employeid);
		if(employe!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(employedao.fetchByEmployId(employeid));
		return new ResponseEntity<ResponseStructure<Customer>>(HttpStatus.FOUND);	
	}
		else {
			throw new EmployeNotFound();
		}
	}

	public ResponseEntity<ResponseStructure<Customer>> updateByEmployeId(int oldemployeid, Employe newemploye) {
		Employe employe=employedao.fetchByEmployId(oldemployeid);
		if(employe!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(employedao.updateByEmployeId(oldemployeid, newemploye));
		return new ResponseEntity<ResponseStructure<Customer>>(HttpStatus.OK);		
		}
		else {
			throw new EmployeNotFound();
		}}
		

	public ResponseEntity<ResponseStructure<Customer>> deleteByEmployeId(int employeid) {
		Employe employe=employedao.fetchByEmployId(employeid);
		if(employe!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData( employedao.deleteByEmployeId(employeid));
		return new ResponseEntity<ResponseStructure<Customer>>(HttpStatus.OK);	
		}

		else {
			throw new EmployeNotFound();
		}}

	public ResponseEntity< ResponseStructure1<Employe>> fetchAllEmploye() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(employedao.fetchAllEmploye());
		return new ResponseEntity<ResponseStructure1<Employe>>(responseStructure1, HttpStatus.FOUND);
	}
}

