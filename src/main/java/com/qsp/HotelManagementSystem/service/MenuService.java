package com.qsp.HotelManagementSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.qsp.HotelManagementSystem.dao.Menudao;
import com.qsp.HotelManagementSystem.dto.Menu;
import com.qsp.HotelManagementSystem.exception.MenuNotFound;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;

@Service
public class MenuService {
	@Autowired
	Menudao menudao;

	@Autowired
	ResponseStructure<Menu> responseStructure;
	
	@Autowired
	ResponseStructure1<Menu> responseStructure1;
	
	public ResponseEntity< ResponseStructure<Menu>> saveMenu(Menu menu) {
		responseStructure.setStatusCode(HttpStatus.CREATED.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(menudao.saveMenu(menu));
		return new ResponseEntity<ResponseStructure<Menu>>(responseStructure, HttpStatus.CREATED);

	}

	public ResponseEntity<ResponseStructure<Menu>> fetchByMenuId(int menuid) {
		Menu menu=menudao.fetchByMenuId(menuid);
		if(menu!=null) {
		responseStructure.setStatusCode(HttpStatus.FOUND.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(menudao.fetchByMenuId(menuid));
		return new ResponseEntity<ResponseStructure<Menu>>(responseStructure, HttpStatus.FOUND);
	}
		else{
			throw new MenuNotFound();
		}
		}

	public ResponseEntity<ResponseStructure<Menu>> updateBymenuId(int oldmenuid, Menu newMenu) {
		Menu menu=menudao.fetchByMenuId(oldmenuid);
		if(menu!=null) {
	responseStructure.setStatusCode(HttpStatus.OK.value());
	responseStructure.setMessage("Sucessfully updated data in Database");
	responseStructure.setData(menudao.updateBymenuId(oldmenuid, newMenu));
	return new ResponseEntity<ResponseStructure<Menu>>(responseStructure, HttpStatus.OK);

	}else{
		throw new MenuNotFound();
	}
	}

	public ResponseEntity<ResponseStructure<Menu>> deleteByMenuId(int menuId) {
		Menu menu=menudao.fetchByMenuId(menuId);
		if(menu!=null) {
		responseStructure.setStatusCode(HttpStatus.OK.value());
		responseStructure.setMessage("Sucessfully inserted data in Database");
		responseStructure.setData(menudao.deleteByMenuId(menuId));
		return new ResponseEntity<ResponseStructure<Menu>>(responseStructure, HttpStatus.OK);
	}else{
		throw new MenuNotFound();
	}
	}

	public ResponseEntity<	ResponseStructure1<Menu> >fetchAllByMenuId() {
		responseStructure1.setStatusCode(HttpStatus.FOUND.value());
		responseStructure1.setMessage("Sucessfully FetchededAll data from Database");
		responseStructure1.setData(menudao.fetchAllByMenuId());
		return new ResponseEntity<ResponseStructure1<Menu>>(responseStructure1, HttpStatus.FOUND);
	}
}
