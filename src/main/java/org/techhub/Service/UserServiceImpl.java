package org.techhub.Service;

import org.techhub.Model.UserModel;
import org.techhub.repository.UserRepositoryImpl;

public class UserServiceImpl implements UserService{

	
	UserRepositoryImpl userRepo=new UserRepositoryImpl();
	
	@Override
	public boolean isAddNewUser(UserModel model) {
		// TODO Auto-generated method stub
		return userRepo.isAddNewUser(model);
	}

}
