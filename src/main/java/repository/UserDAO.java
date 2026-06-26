package repository;

import domain.User;

public interface UserDAO {

	int insert(User user);

	User getUser(User user);

	int lastloginUpdate(String id);

	int update(User user);

	int deleteUser(String id);

}
