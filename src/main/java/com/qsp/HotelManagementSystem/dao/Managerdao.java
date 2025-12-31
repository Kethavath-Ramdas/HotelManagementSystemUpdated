package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Manager;
import com.qsp.HotelManagementSystem.repo.Managerrepo;

@Repository
public class Managerdao {
	@Autowired
	Managerrepo managerrepo;

	public Manager saveManager(Manager manager) {
		return managerrepo.save(manager);
	}

	public Manager fetchByManagerId(int managerid) {
		Optional<Manager>manager= managerrepo.findById(managerid);
		if(manager.isPresent()) {
			return manager.get();
		}
		return null;
	}

	public Manager updateByManagerid(int oldmanagerid, Manager newmanager) {
		newmanager.setManagerid(oldmanagerid);
		return managerrepo.save(newmanager);
	}

	public Manager deleteByManagerId(int managerId) {
		Manager manager = managerrepo.findById(managerId).get();

		managerrepo.delete(manager);
		return manager;
	}

	public List<Manager> fetchAllManager() {
		return managerrepo.findAll();
	}

}
