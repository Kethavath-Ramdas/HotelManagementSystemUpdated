package com.qsp.HotelManagementSystem.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.qsp.HotelManagementSystem.dto.Menu;
import com.qsp.HotelManagementSystem.service.MenuService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;
@RestController
public class MenuControler {
	@Autowired
	MenuService menuService;
@PostMapping("/saveMenu")
	public ResponseEntity<ResponseStructure<Menu>> saveMenu(@RequestBody Menu menu) {
		return menuService.saveMenu(menu);
	}
@GetMapping("/fetchByMenuId")
	public ResponseEntity<ResponseStructure<Menu>> fetchByMenuId(@RequestParam int menuid) {
		return menuService.fetchByMenuId(menuid);
	}
@PutMapping("/updateBymenuId")
	public ResponseEntity<ResponseStructure<Menu>> updateBymenuId(@RequestParam int oldmenuid,@RequestBody  Menu newMenu) {
		return menuService.updateBymenuId(oldmenuid, newMenu);
	}
@DeleteMapping("/deleteByMenuId")
	public ResponseEntity<ResponseStructure<Menu>> deleteByMenuId(@RequestParam int menuId) {
		return menuService.deleteByMenuId(menuId);
	}
@GetMapping("/fetchAllByMenuId")
	public ResponseEntity<ResponseStructure1<Menu>> fetchAllByMenuId() {
		return menuService.fetchAllByMenuId();
	}

}

