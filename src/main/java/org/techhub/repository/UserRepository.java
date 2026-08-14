package org.techhub.repository;

import org.techhub.Model.UserModel;
import java.util.*;
public interface UserRepository {

	
	public boolean isAddNewUser(UserModel model);
	public List<UserModel> getAllTenants();
}
