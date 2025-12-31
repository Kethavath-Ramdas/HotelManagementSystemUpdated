package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Managerdao;
import com.qsp.HotelManagementSystem.dto.Manager;
import com.qsp.HotelManagementSystem.exception.ManagerNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class ManagerService {
	@Autowired
	Managerdao managerDao;
	@Autowired
	Managerdao managerdao;

	@Autowired
	ResponseStructure<Manager> responseStructure;
	
	@Autowired
	ResponseStructure1<Manager> responseStructure1;
	

	public ResponseEntity< ResponseStructure<Manager>> saveManager(Manager manager) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(managerDao.saveManager(manager));
		return new ResponseEntity<ResponseStructure<Manager>>(responseStructure, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Manager>> fetchByManagerId(int managerid) {
		Manager manager=managerdao.fetchByManagerId(managerid);
		if(manager!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(managerdao.fetchByManagerId(managerid));
		return new ResponseEntity<ResponseStructure<Manager>>(responseStructure, HttpStatus.FOUND);
	}
		else {
			throw new ManagerNotFound();
		}}

	public ResponseEntity<ResponseStructure<Manager>> updateByManagerid(int oldmanagerid, Manager newmanager) {
		Manager manager=managerdao.fetchByManagerId(oldmanagerid);
		if(manager!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully updated data in Database");
		responseStructure.setData(managerdao.updateByManagerid(oldmanagerid, newmanager));
		return new ResponseEntity<ResponseStructure<Manager>>(responseStructure, HttpStatus.OK);
	}
		else {
			throw new ManagerNotFound();
		}}


	public ResponseEntity<ResponseStructure<Manager>> deleteByManagerId(int managerId) {
		Manager manager=managerdao.fetchByManagerId(managerId);
		if(manager!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData( managerdao.deleteByManagerId(managerId));
		return new ResponseEntity<ResponseStructure<Manager>>(responseStructure, HttpStatus.OK);
	}else {
		throw new ManagerNotFound();
	}}


	public ResponseStructure1<Manager> fetchAllManager() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(managerdao.fetchAllManager());
		return responseStructure1;
	}

}
