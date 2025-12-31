package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Employe;
import com.qsp.HotelManagementSystem.repo.Employerepo;

@Repository
public class Employedao {
	@Autowired
	Employerepo employerepo;

	public Employe saveEmploye(Employe employe) {
		return employerepo.save(employe);
	}

	public Employe fetchByEmployId(int employeid) {
	Optional<Employe>employe= employerepo.findById(employeid);
	if(employe.isPresent()) {
		return employe.get();
	}
	return null;
	}

	public Employe updateByEmployeId(int oldemployeid, Employe newemploye) {
		newemploye.setEmployeid(oldemployeid);
		employerepo.save(newemploye);
		return newemploye;
	}

	public Employe deleteByEmployeId(int employeid) {
		Employe employe = employerepo.findById(employeid).get();
		employerepo.delete(employe);
		return employe;
	}

	public List<Employe> fetchAllEmploye() {
		return employerepo.findAll();
	}
}
