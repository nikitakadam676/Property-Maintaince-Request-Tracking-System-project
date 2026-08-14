package org.techhub.Service;
import java.util.*;

import org.techhub.Model.PropertyModel;
public interface PropertyService {
public boolean isSaveProperty(PropertyModel model);
public List<PropertyModel> getAllProperties();
public PropertyModel updateProperty(PropertyModel model);
public boolean isDeleteProperty(int ProId);
	
}
