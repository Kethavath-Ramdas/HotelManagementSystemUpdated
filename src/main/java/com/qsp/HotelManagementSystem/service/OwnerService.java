package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Ownerdao;
import com.qsp.HotelManagementSystem.dto.Owner;
import com.qsp.HotelManagementSystem.dto.Resturant;

import com.qsp.HotelManagementSystem.dto.UserDetail;
import com.qsp.HotelManagementSystem.repo.Ownerrepo;
import com.qsp.HotelManagementSystem.repo.UserDetailRepo;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;
import com.qsp.HotelManagementSystemDtoss.OwnerRegistration;

@Service
public class OwnerService {
	@Autowired
	Ownerdao ownerdao;

	@Autowired
	ResponseStructure<Owner> responseStructure;
	@Autowired
	ResponseStructure1<Owner> responseStructure1;
	@Autowired
	private Ownerrepo ownerrepo;
	
	@Autowired
    private UserDetailRepo userDetailRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Owner registerOwner(OwnerRegistration request) {

        // 1️⃣ Create UserDetail (AUTH TABLE)
        UserDetail user = new UserDetail();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole("ROLE_OWNER"); // ✅ FIXED

        userDetailRepo.save(user);

        // 2️⃣ Create Owner (BUSINESS TABLE)
        Owner owner = new Owner();
        owner.setOwnername(request.getOwnername());
        owner.setOwnerphone(request.getOwnerphone());
        owner.setOwnernetworth(request.getOwnernetworth());
        owner.setUserDetail(user);

        return ownerrepo.save(owner);
    }
	
	public ResponseEntity< ResponseStructure<Owner> > saveOwner(Owner owner) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(ownerdao.saveOwner(owner));
		return new ResponseEntity<ResponseStructure<Owner>>(responseStructure, HttpStatus.CREATED);

	}

	public ResponseEntity<ResponseStructure<Owner>>  fetchByownerid(int ownerid) {
		Owner owner=ownerdao.fetchByOwnerId(ownerid);
		if(owner!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(ownerdao.fetchByOwnerId(ownerid));
		return new ResponseEntity<ResponseStructure<Owner>>(responseStructure, HttpStatus.FOUND);

	}
		else {
		return null;
	}}

	public ResponseEntity<ResponseStructure<Owner>>  updateByownerId(int oldOwnerId, Owner newOwner) {
		Owner owner=ownerdao.fetchByOwnerId(oldOwnerId);
		if(owner!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully updated data in Database");
		responseStructure.setData(ownerdao.updateByOwnerId(oldOwnerId, newOwner));
		return new ResponseEntity<ResponseStructure<Owner>>(responseStructure, HttpStatus.OK);

	}
		else {
			return null;
		}}

	public ResponseEntity<ResponseStructure<Owner>>  deleteByOwnerId(int ownerid) {
		Owner owner=ownerdao.fetchByOwnerId(ownerid);
		if(owner!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(ownerdao.deleteByOwnerId(ownerid));
		return new ResponseEntity<ResponseStructure<Owner>>(responseStructure, HttpStatus.OK);
	}
		else {
			return null;
		}}

	public ResponseEntity< ResponseStructure1<Owner>> fetchByAllOwnerId() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(ownerdao.fetchByAllOwnerId());
		return new ResponseEntity<ResponseStructure1<Owner>>(responseStructure1, HttpStatus.FOUND);
	}
	
	public ResponseEntity< ResponseStructure1<Owner>> fetchAll() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(ownerrepo.findAll());
		return new ResponseEntity<ResponseStructure1<Owner>>(responseStructure1, HttpStatus.FOUND);
	}
	
	public Owner addExistingResturantToExistingOwner(int resturantId,int ownerId) {
		return ownerdao.addExistingResturantToExistingOwner(resturantId, ownerId);
	}
	public Owner addnewResturantToExistingOwner(Resturant resturant,int ownerId) {
		return ownerdao.addnewResturantToExistingOwner(resturant, ownerId);
	}

}