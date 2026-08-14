package org.techhub.Service;

import java.util.List;

import org.techhub.Model.PropertyModel;
import org.techhub.repository.PropertyRepositoryImpl;

public class PropertyServiceImpl implements PropertyService{
 
	
	private PropertyRepositoryImpl propRepo=new PropertyRepositoryImpl();
	
	@Override
	public boolean isSaveProperty(PropertyModel model) {
		// TODO Auto-generated method stub
		 boolean b = propRepo.isSaveProperty(model);
		return b;
		
	}

	@Override
	public List<PropertyModel> getAllProperties() {
		// TODO Auto-generated method stub
		return propRepo.getAllProperties();
	}

	@Override
	public PropertyModel updateProperty(PropertyModel model) {
		// TODO Auto-generated method stub
		return propRepo.updateProperty(model);
	}

	@Override
	public boolean isDeleteProperty(int ProId) {
		// TODO Auto-generated method stub
		return propRepo.isDeleteProperty(ProId);
	}

}
