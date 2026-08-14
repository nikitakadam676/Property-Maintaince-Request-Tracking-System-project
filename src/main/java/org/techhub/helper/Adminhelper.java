package org.techhub.helper;

import java.util.*;

import org.techhub.Model.PropertyModel;
import org.techhub.Model.UserModel;

public class Adminhelper {

	public static void startWorking() {

		do {
			Scanner xyz = new Scanner(System.in);
			System.out.println("Enter your choice");
			System.out.println("1:Add New Property");
			System.out.println("2:View All Properties");
			System.out.println("3:Delete a Property using its id ");
			System.out.println("4: Update Property");
			System.out.println("5:add new user i.e tenant or Technician");
			System.out.println("6: Rent property");
			System.out.println("7:show all Rented properties");
			System.out.println("8: View registered complains");

			int choice = xyz.nextInt();
			xyz.nextLine();
			switch (choice) {
			case 1:
				xyz.nextLine();
				System.out.println("Enter property name and property address");
				String propertyName = xyz.nextLine();
				String propertyAddress = xyz.nextLine();
				PropertyModel propModel = new PropertyModel();
				propModel.setName(propertyName);
				propModel.setAddress(propertyAddress);
				boolean result = Serviceshelper.propertyService.isSaveProperty(propModel);
				if (result) {
					System.out.println("Property added successfully");
				} else {
					System.out.println("Property not added...");
				}
				break;
			case 2:
				List<PropertyModel> list = Serviceshelper.propertyService.getAllProperties();
				list.forEach((model) -> System.out.println(
						model.getPid() + "\t" + model.getName() + "\t" + model.getAddress() + "\t" + model.isStatus()));
				break;
			case 3:
				System.out.println("Enter property id for delete property");
				int propId = xyz.nextInt();
				boolean b = Serviceshelper.propertyService.isDeleteProperty(propId);
				if (b) {

					System.out.println("Property deleted successfully");
				} else {
					System.out.println("Property not present using id" + propId);
				}
				break;
			case 4:
				System.out.println("enter a property name and address as well as id");
				String name = xyz.nextLine();
				String address = xyz.nextLine();
				propId = xyz.nextInt();
				PropertyModel model = new PropertyModel();
				model.setName(name);
				model.setAddress(address);
				model.setPid(propId);
				PropertyModel m = Serviceshelper.propertyService.updateProperty(model);
				if (m != null) {
					System.out.println("Updated property date");
					System.out.println(m.getPid() + "\t" + m.getName() + "\t" + m.getAddress());

				}
				break;
			case 5:
				System.out.println("enter name email contact role password and status");
				name = xyz.nextLine();
				String email = xyz.nextLine();
				String contact = xyz.nextLine();
				String role = xyz.nextLine();
				String password = xyz.nextLine();
				UserModel umodel = new UserModel();
				umodel.setName(name);
				umodel.setEmail(email);
				umodel.setContact(contact);
				umodel.setPassword(password);
				umodel.setRole(role);
				b = Serviceshelper.userService.isAddNewUser(umodel);
				if (b) {
					System.out.println("User Added Successsfully....");
				} else {
					System.out.println("Some problem is there....");
				}
				break;
			case 8:
				List<Object[]> compList = Serviceshelper.validateAdmin.getAllPendingComplains();
				System.out.println("Show all pending complains");
				System.out.println("===================");
				for (Object o[] : compList) {
					System.out.println(
							o[0] + "\t" + o[1] + "\t" + o[2] + "\t" + o[3] + "\t" + o[4] + "\t" + o[5] + "\t" + o[6]);

				}

				System.out.println("Show all Technician");
				List<UserModel> userRegList = Serviceshelper.validateAdmin.getAllUsers();
				for (UserModel um : userRegList) {
					if ("technician".equals(um.getRole()) && um.isSatatus() == false) {
						System.out.println(
								um.getUserId() + "\t" + um.getName() + "\t" + um.getContact() + "\t" + um.getEmail());
					}

				}
				System.out.println("\n\nAllocate Technician for above complain");
				int techid=xyz.nextInt();
				int compid=xyz.nextInt();
				result=Serviceshelper.validateAdmin.isAllocateComplain(techid, compid);
				if(result) {
					System.out.println("Allocated Technician for complain");
				}
				else {
					System.out.println("some problem is there..");
				}
				break;

			case 9:
				break;
			default:
				System.out.println("wrong choice");
			}
		} while (true);

	}

}
