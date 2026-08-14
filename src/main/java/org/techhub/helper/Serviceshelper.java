package org.techhub.helper;
import org.techhub.Service.*;
public class Serviceshelper {
public static PropertyService propertyService =new PropertyServiceImpl();
public static UserService userService=new UserServiceImpl();
 public static TenantValidationService tenantService = new TenantValidationServiceImpl();
public static ValidateAdminImpl validateAdmin =new ValidateAdminImpl();

}
