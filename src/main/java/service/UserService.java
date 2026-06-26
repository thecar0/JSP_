package service;

import domain.User;

public interface UserService {

	int insert(User user);

	User getUser(User user);

	int lastloginUpdate(String id);

	int update(User user);

	int deleteUser(String id);


}
