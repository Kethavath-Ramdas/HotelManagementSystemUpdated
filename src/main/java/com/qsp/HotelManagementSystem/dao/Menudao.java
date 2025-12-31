package com.qsp.HotelManagementSystem.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.qsp.HotelManagementSystem.dto.Food;
import com.qsp.HotelManagementSystem.dto.Menu;
import com.qsp.HotelManagementSystem.repo.Menurepo;

@Repository
public class Menudao {
	@Autowired
	Menurepo menurepo;
	@Autowired
	Fooddao fooddao;

	public Menu saveMenu(Menu menu) {
		return menurepo.save(menu);
	}

	public Menu fetchByMenuId(int menuid) {
		Optional<Menu>menu= menurepo.findById(menuid);
		if(menu.isPresent()) {
			return menu.get();
		}
		return null;
	}

	public Menu updateBymenuId(int oldmenuid, Menu newMenu) {
		newMenu.setMenuid(oldmenuid);
		return menurepo.save(newMenu);
	}

	public Menu deleteByMenuId(int menuId) {
		Menu menu = menurepo.findById(menuId).get();
		menurepo.delete(menu);
		return menu;
	}

	public List<Menu> fetchAllByMenuId() {
		return menurepo.findAll();
	}

	public Menu addExistingFoodToExistingMenu(int foodid, int menuid) {
		Menu menu = fetchByMenuId(menuid);
		Food food = fooddao.fetchByFoodId(foodid);
		List<Food> list = menu.getFood();
		list.add(food);
		menu.setFood(list);
		return saveMenu(menu);
	}

	public Menu addnewFoodToExistingMenu(Food food, int menuid) {
		Menu menu = fetchByMenuId(menuid);
		List<Food> list = menu.getFood();
		list.add(food);
		menu.setFood(list);
		return saveMenu(menu);
	}

}
