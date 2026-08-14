package org.techhub.Service;

import java.util.List;

import org.techhub.Model.AdminLogin;
import org.techhub.Model.UserModel;
import org.techhub.repository.*;

public class ValidateAdminImpl implements ValidateAdmin {
 ValidateAdminRepo validateRepo=new ValidateAdminRepoImpl();
	@Override
	public boolean verifyAdminLogin(AdminLogin login) {
		
		return validateRepo.validateAdminLogin(login);
	}
	@Override
	public List<Object[]> getAllPendingComplains() {
		// TODO Auto-generated method stub
		return validateRepo.getAllPendingComplaints();
	}
	@Override
	public List<UserModel> getAllUsers() {
		// TODO Auto-generated method stub
		return validateRepo.getAllUsers();
	}
	@Override
	public boolean isAllocateComplain(int userid, int compid) {
		// TODO Auto-generated method stub
		return validateRepo.isAllocateComplain(userid,compid);
	}

}
