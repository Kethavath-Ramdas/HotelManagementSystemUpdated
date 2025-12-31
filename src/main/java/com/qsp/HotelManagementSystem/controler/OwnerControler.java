package com.qsp.HotelManagementSystem.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.qsp.HotelManagementSystem.dto.Owner;
import com.qsp.HotelManagementSystem.dto.Resturant;
import com.qsp.HotelManagementSystem.service.OwnerService;
import com.qsp.HotelManagementSystem.util.ResponseStructure;
import com.qsp.HotelManagementSystem.util.ResponseStructure1;
import com.qsp.HotelManagementSystemDtoss.OwnerRegistration;

@RestController
@RequestMapping("/owner")
public class OwnerControler {
	@Autowired
	private OwnerService ownerService;

	@PostMapping("/register")
	public ResponseEntity<Owner> registerOwner(@RequestBody OwnerRegistration request) {
		return ResponseEntity.ok(ownerService.registerOwner(request));
	}

	@PostMapping("/saveOwner")
	public ResponseEntity<ResponseStructure<Owner>> saveOwner(@RequestBody Owner owner) {
		return ownerService.saveOwner(owner);
	}

	@GetMapping("/fetchByownerid")
	public ResponseEntity<ResponseStructure<Owner>> fetchByownerid(@RequestParam int ownerid) {
		return ownerService.fetchByownerid(ownerid);

	}

	@PutMapping("/updateByownerId")
	public ResponseEntity<ResponseStructure<Owner>> updateByownerId(@RequestParam int oldOwnerId,
			@RequestBody Owner newOwner) {
		return ownerService.updateByownerId(oldOwnerId, newOwner);

	}

	@DeleteMapping("/deleteByOwnerId")
	public ResponseEntity<ResponseStructure<Owner>> deleteByOwnerId(@RequestParam int ownerId) {
		return ownerService.deleteByOwnerId(ownerId);
	}

	@GetMapping("/fetchByA11Owner")
	public ResponseEntity<ResponseStructure1<Owner>> fetchByA11Owner() {
		return ownerService.fetchByAllOwnerId();
	}

	@GetMapping("/fetchAll")
	public ResponseEntity<ResponseStructure1<Owner>> fetchAll() {
		return ownerService.fetchAll();
	}

	@GetMapping("/page")
	public String ownerPage(Model model) {

		ResponseEntity<ResponseStructure1<Owner>> response = ownerService.fetchByAllOwnerId();

		model.addAttribute("owners", response.getBody().getData());

		return "owner";
	}

	@PutMapping("/addExistingResturantToExistingOwner")
	public Owner addExistingResturantToExistingOwner(@RequestParam int resturantId, @RequestParam int ownerId) {
		return ownerService.addExistingResturantToExistingOwner(resturantId, ownerId);
	}

	public Owner addnewResturantToExistingOwner(Resturant resturant, int ownerId) {
		return ownerService.addnewResturantToExistingOwner(resturant, ownerId);
	}
}