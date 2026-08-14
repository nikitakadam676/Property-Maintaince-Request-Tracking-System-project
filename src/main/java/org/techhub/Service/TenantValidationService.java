package org.techhub.Service;

import org.techhub.Model.MaintainceModel;

public interface TenantValidationService {

	public int isTenantValidate(String username, String password);
	public void setTenantLogin(int userid);
	public int getTenantId();
	public boolean isRegisterComplain(MaintainceModel model);
	
	
}
