package service;

 

import java.util.HashMap;
import java.util.Map;
import models.User;

 

public class LoginService {
private Map<String, User> users = new HashMap<>();

 

public LoginService() {
users.put("admin", new User("admin", "admin123", "admin"));
users.put("student", new User("student", "stud123", "student"));
}

 

public boolean authenticate(String username, String password) {
User user = users.get(username);
return user != null && user.getPassword().equals(password);
}

 

public String getUserRole(String username) {
User user = users.get(username);
return user != null ? user.getRole() : null;
}
}