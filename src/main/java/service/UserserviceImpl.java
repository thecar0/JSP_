package service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.User;
import repository.BoardDAOImpl;
import repository.UserDAO;
import repository.UserDAOImpl;

public class UserserviceImpl implements UserService {

	// log 객체
	private static final Logger log = LoggerFactory.getLogger(UserserviceImpl.class);

	private UserDAO udao;
	
	public UserserviceImpl() {
		udao = new UserDAOImpl();
	}

	@Override
	public int insert(User user) {
		log.info(">>> insert serviceImpl in!!");
		return udao.insert(user);
	}

	@Override
	public User getUser(User user) {
		log.info(">>> get serviceImpl in!!");
		return udao.getUser(user);
	}

	@Override
	public int lastloginUpdate(String id) {
		// TODO Auto-generated method stub
		return udao.lastloginUpdate(id);
	}

	@Override
	public int update(User user) {
		// TODO Auto-generated method stub
		return udao.update(user);
	}

	@Override
	public int deleteUser(String id) {
		// TODO Auto-generated method stub
		return udao.deleteUser(id);
	}
}