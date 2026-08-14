package org.techhub.repository;

import org.techhub.Model.AdminLogin;
import org.techhub.Model.UserModel;

import java.util.*;
public interface ValidateAdminRepo {

	public boolean validateAdminLogin(AdminLogin login);
	List<Object[]> getAllPendingComplaints();
	List<UserModel> getAllUsers();
	public boolean isAllocateComplain(int userid, int compid);
}
