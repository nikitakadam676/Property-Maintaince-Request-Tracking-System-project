package org.techhub.Service;

import org.techhub.Model.MaintainceModel;
import org.techhub.repository.TenantRepositoryImpl;

public class TenantValidationServiceImpl implements TenantValidationService {

	
	TenantRepositoryImpl tenantRepo = new TenantRepositoryImpl();
	@Override
	public int isTenantValidate(String username, String password) {
		// TODO Auto-generated method stub
		return tenantRepo.isTenantValidate(username, password);
	}

	@Override
	public void setTenantLogin(int userid) {
		
		
	}

	@Override
	public int getTenantId() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public boolean isRegisterComplain(MaintainceModel model) {
		// TODO Auto-generated method stub
		return tenantRepo.isRegisterComplain(model);
	}

}
