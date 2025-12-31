package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Branch;
import com.qsp.HotelManagementSystem.dto.Resturant;
import com.qsp.HotelManagementSystem.repo.Resturantrepo;

@Repository
public class Resturantdao {
	@Autowired
	Resturantrepo resturantrepo;
	@Autowired
	Branchdao branchdao;
	public Resturant saveResturant(Resturant resturant) {
		return resturantrepo.save(resturant);
	}

	public Resturant fetchByResturantId(int resturantid) {
	Optional<Resturant>resturant=resturantrepo.findById(resturantid);
	if(resturant.isPresent()) {
		return resturant.get();
	}
	return null;
	}

	public Resturant updateByResturantId(int oldresturantid, Resturant newresturant) {
		newresturant.setResturantid(oldresturantid);
		return resturantrepo.save(newresturant);
	}

	public Resturant deleteByResturantId(int resturantid) {
		Resturant resturant = resturantrepo.findById(resturantid).get();
		resturantrepo.delete(resturant);
		return resturant;
	}

	public List<Resturant> fetchByAllResturantId() {
		return resturantrepo.findAll();
	}
	public Resturant addExistingBranchToExistingResturant(int branchid,int resturantid) {
		Resturant resturant =fetchByResturantId(resturantid);
		Branch branch=branchdao.fetchByBranchId(branchid);
		List<Branch>list=resturant.getBranch();
		list.add(branch);
		resturant.setBranch(list);
		return saveResturant(resturant);
	}
	public Resturant addNewBranchToExistingResturant(Branch branch,int resturantid) {
		Resturant resturant =fetchByResturantId(resturantid);
		List<Branch>list=resturant.getBranch();
		list.add(branch);
		resturant.setBranch(list);
		return saveResturant(resturant);





	}

}
