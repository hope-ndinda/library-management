package it.objectmethod.demo.spring.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import it.objectmethod.demo.spring.models.UserObject;
import it.objectmethod.demo.spring.repository.UserRepository;

@Service
public class UsersService {

	@Autowired
	private UserRepository ur;

	@Autowired
	private JwtService jwt;

	public Iterable<UserObject> getAllUsers() {
		return ur.findAll();
	}

	public void clearList() {
		ur.deleteAll();
	}

	public void removeUser(Long index) {
		ur.deleteById(index);
	}

	public UserObject getOneUser(Long index) {
		return ur.findById(index).orElse(null);
	}

	public void editUser(Long index, String username, String password) {
		UserObject user = ur.findById(index).orElse(null);
		if (user != null) {
			user.setUsername(username);
			user.setPassword(password); // Assuming MD5 is applied before saving or in DB
			ur.save(user);
		}
	}

	public String login(String username, String password) {
		UserObject user = ur.login(username, password);

		if (user != null) {
			return jwt.createJWTToken(user);
		}
		return null;
	}

	public UserObject register(String username, String password) {
		UserObject existing = ur.findByUsername(username);
		if (existing != null) {
			return null; // user already exists
		}

		UserObject newUser = new UserObject();
		newUser.setUsername(username);
		newUser.setPassword(password); // MD5 applied in DB query
		newUser.setRole("user");
		return ur.save(newUser);
	}
}
