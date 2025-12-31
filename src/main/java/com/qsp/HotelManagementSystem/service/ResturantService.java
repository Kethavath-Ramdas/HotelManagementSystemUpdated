package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Resturantdao;
import com.qsp.HotelManagementSystem.dto.Branch;
import com.qsp.HotelManagementSystem.dto.Resturant;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class ResturantService {
	
	@Autowired
	Resturantdao resturantdao;
	@Autowired
	ResponseStructure<Resturant> responseStructure;
	
	@Autowired
	ResponseStructure1<Resturant> responseStructure1;

	public 	ResponseEntity<ResponseStructure<Resturant>>  saveResturant(Resturant resturant) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(resturantdao.saveResturant(resturant));
		return new ResponseEntity<ResponseStructure<Resturant>>(responseStructure, HttpStatus.OK);

	}

	public 	ResponseEntity<ResponseStructure<Resturant>>  fetchByResturantId(int resturantid) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(resturantdao.fetchByResturantId(resturantid));
		return new ResponseEntity<ResponseStructure<Resturant>>(responseStructure, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<Resturant>> updateByResturantId(int oldresturantid, Resturant newresturant) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully updated data in Database");
		responseStructure.setData(resturantdao.updateByResturantId(oldresturantid, newresturant));
		return new ResponseEntity<ResponseStructure<Resturant>>(responseStructure, HttpStatus.OK);
		}

	public ResponseStructure<Resturant> deleteByResturantId(int resturantid) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(resturantdao.deleteByResturantId(resturantid));
		return responseStructure;
	}

	public ResponseEntity< ResponseStructure1<Resturant>> fetchByAllResturantId() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(resturantdao.fetchByAllResturantId());
		return new ResponseEntity<ResponseStructure1<Resturant>>(responseStructure1, HttpStatus.FOUND);
	}
	public Resturant addExistingBranchToExistingResturant(int branchid,int resturantid) {
		return resturantdao.addExistingBranchToExistingResturant(branchid, resturantid);
	}
	public Resturant addNewBranchToExistingResturant(Branch branch,int resturantid) {
return resturantdao.addNewBranchToExistingResturant(branch, resturantid);
}}
