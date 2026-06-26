package repository;

import org.apache.ibatis.session.SqlSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import domain.User;
import orm.DatabaseBuilder;

public class UserDAOImpl implements UserDAO {
	private static final Logger log = LoggerFactory.getLogger(UserDAOImpl.class);
	
private SqlSession sql;
	
	public UserDAOImpl() {
		new DatabaseBuilder();
		sql = DatabaseBuilder.getFactory().openSession();
	}

	@Override
	public int insert(User user) {
		log.info(">>> insert daoImple in~!!!");
		
		int isOk = sql.insert("UserMapper.add", user);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public User getUser(User user) {
		return sql.selectOne("UserMapper.login",user);
	}

	@Override
	public int lastloginUpdate(String id) {
		int isOk = sql.insert("UserMapper.lastLogin", id);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int update(User user) {
		int isOk = sql.insert("UserMapper.updateUser", user);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}

	@Override
	public int deleteUser(String id) {
		// TODO Auto-generated method stub
		int isOk = sql.insert("UserMapper.delete", id);
		if(isOk > 0) sql.commit();
		
		return isOk;
	}
}
