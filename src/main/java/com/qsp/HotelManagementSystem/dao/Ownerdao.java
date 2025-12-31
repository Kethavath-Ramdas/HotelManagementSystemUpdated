package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Owner;
import com.qsp.HotelManagementSystem.dto.Resturant;
import com.qsp.HotelManagementSystem.repo.Ownerrepo;

@Repository
public class Ownerdao {
	@Autowired
	Ownerrepo ownerrepo;
@Autowired
Resturantdao resturantdao;
	public Owner saveOwner(Owner owner) {
		return ownerrepo.save(owner);
	}

	public Owner fetchByOwnerId(int OwnerId) {
		Optional<Owner>owner= ownerrepo.findById(OwnerId);
	if(owner.isPresent()) {
		return owner.get();
	}
	return null;
	}

	public Owner updateByOwnerId(int oldOwnerId, Owner newOwner) {
		newOwner.setOwnerid(oldOwnerId);
		return ownerrepo.save(newOwner);

	}

	public Owner deleteByOwnerId(int ownerid) {
		Owner owner = ownerrepo.findById(ownerid).get();
		ownerrepo.delete(owner);
		return owner;
	}

	public List<Owner> fetchByAllOwnerId() {
		return ownerrepo.findAll();
	}
public Owner addExistingResturantToExistingOwner(int resturantId,int ownerId) {
	Owner owner=fetchByOwnerId(ownerId);
	Resturant resturant=resturantdao.fetchByResturantId(resturantId);
	owner.setResturant(resturant);
	return saveOwner(owner);
}
public Owner addnewResturantToExistingOwner(Resturant resturant,int ownerId) {
	Owner owner=fetchByOwnerId(ownerId);
	owner.setResturant(resturant);
	return saveOwner(owner);	
}
}
