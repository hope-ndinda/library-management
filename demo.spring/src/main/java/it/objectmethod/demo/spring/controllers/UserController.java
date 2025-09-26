package it.objectmethod.demo.spring.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import it.objectmethod.demo.spring.models.UserObject;
import it.objectmethod.demo.spring.services.UsersService;

@CrossOrigin
@RestController
public class UserController {

	@Autowired
	private UsersService us;

	@GetMapping(value = "/users/all", produces = MediaType.APPLICATION_JSON_VALUE)
	public Iterable<UserObject> getAllUsers() {
		return us.getAllUsers();
	}

	@PostMapping("/users/login")
	public ResponseEntity<String> login(@RequestBody UserObject userObject) {
		String token = us.login(userObject.getUsername(), userObject.getPassword());
		if (token == null) {
			return new ResponseEntity<>("Login failed", HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>(token, HttpStatus.OK);
	}

	@PostMapping("/users/register")
	public ResponseEntity<String> register(@RequestBody UserObject userObject) {
		UserObject registeredUser = us.register(userObject.getUsername(), userObject.getPassword());
		if (registeredUser == null) {
			return new ResponseEntity<>("User already exists", HttpStatus.BAD_REQUEST);
		}
		return new ResponseEntity<>("Registration successful", HttpStatus.OK);
	}

	@GetMapping("/users/get/{index}")
	public ResponseEntity<UserObject> getOneUser(@PathVariable Long index) {
		UserObject user = us.getOneUser(index);
		return (user != null) ? ResponseEntity.ok(user) : ResponseEntity.notFound().build();
	}

	@DeleteMapping("/users/remove/{index}")
	public ResponseEntity<Void> removeUser(@PathVariable Long index) {
		us.removeUser(index);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/users/edit/{index}/{username}/{password}")
	public ResponseEntity<Void> editUser(@PathVariable Long index, @PathVariable String username, @PathVariable String password) {
		us.editUser(index, username, password);
		return ResponseEntity.ok().build();
	}

	@PostMapping("/users/clear")
	public ResponseEntity<Void> clearList() {
		us.clearList();
		return ResponseEntity.noContent().build();
	}
}
