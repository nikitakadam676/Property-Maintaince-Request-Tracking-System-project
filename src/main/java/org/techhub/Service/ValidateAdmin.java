package org.techhub.Service;

import org.techhub.Model.AdminLogin;
import org.techhub.Model.UserModel;

import java.util.*;
public interface ValidateAdmin {

	boolean verifyAdminLogin(AdminLogin login);
	List<Object[]> getAllPendingComplains();
	List<UserModel> getAllUsers();
	public boolean isAllocateComplain(int userid, int compid); 
}
