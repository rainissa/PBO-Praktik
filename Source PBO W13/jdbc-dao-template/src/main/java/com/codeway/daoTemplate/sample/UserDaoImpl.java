package com.codeway.daoTemplate.sample;

import com.codeway.daoTemplate.dao.GenericDaoImpl;
//import com.codeway.daoTemplate.utils.TemplateLogger;
//import com.codeway.daoTemplate.utils.PooledDataSource;

public class UserDaoImpl extends GenericDaoImpl<Integer, User> {

	public UserDaoImpl() {
		super(User.class, new MyDataSource());

//		super(User.class, PooledDataSource.getInstance());
//		TemplateLogger.shouldLog =false;
	}
	
	public User getUserByMobileNo(String mobile) throws Exception {
		 return getSingleEntity("mobile=?", mobile);
	}

//	public List<User> searchUsersByName(String name) throws Exception {
//		return getList("name like ?", "%"+name+"%");
//	}
//	private static UserDaoImpl instance;
//	
//	public static UserDaoImpl getInstance() {
//		if(instance ==null){
//			synchronized (UserDaoImpl.class) {
//	            if(instance == null){
//	                instance = new UserDaoImpl();
//	            }
//	        }
//		}
//		return instance;
//	}
	
	public static void main(String[] args) throws Exception{

		UserDaoImpl userDao = new UserDaoImpl();
		java.util.Scanner input = new java.util.Scanner(System.in);
		
		User user = new User();
		// create
		user.setEmail("test@abc1.com");
		user.setName("user 2 ");
		user.setMobile("999999998");
		userDao.save(user);

		// read
		User existing = userDao.get(user.getId());
		System.out.println("Setelah insert: " + existing.getName() + ", " + existing.getEmail());

		// update
		existing.setName("user 2 updated");
		existing.setEmail("baru@abc1.com");
		existing.setModified(new java.sql.Timestamp(System.currentTimeMillis()));
		userDao.update(existing);

		User updated = userDao.get(existing.getId());
	    System.out.println("Setelah update: " + updated.getName() + ", " + updated.getEmail());
		
		// delete
		System.out.print("Hapus user dengan id " + updated.getId() + "? (y/n): ");
		String jawab = input.nextLine();
		if (jawab.equalsIgnoreCase("y")) {
			userDao.remove(updated.getId());
			User deleted = userDao.get(updated.getId());
			System.out.println("Setelah delete: " + (deleted == null ? "data sudah tidak ada" : "data masih ada"));
		} else {
			System.out.println("Data tidak dihapus.");
		}
		input.close();
	}
}
