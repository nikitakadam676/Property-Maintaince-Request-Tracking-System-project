package org.techhub.repository;

import org.techhub.Model.MaintainceModel;

public interface TenantRepository {
	public int isTenantValidate(String username, String password);
	public boolean isRegisterComplain(MaintainceModel model);
	
}
