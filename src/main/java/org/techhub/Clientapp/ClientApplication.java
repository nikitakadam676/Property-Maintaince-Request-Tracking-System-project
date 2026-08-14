package org.techhub.Clientapp;

import java.util.*;

import org.techhub.Model.AdminLogin;
import org.techhub.Service.ValidateAdmin;
import org.techhub.Service.ValidateAdminImpl;
import org.techhub.helper.Adminhelper;
import org.techhub.helper.Serviceshelper;
import org.techhub.helper.TenantHelper;

public class ClientApplication {

	public static void main(String[] args) {

		do {

			Scanner xyz = new Scanner(System.in);
			System.out.println("1:Admin Login");
			System.out.println("2:Tenant Login");
			System.out.println("Enter your choice");

			int choice = xyz.nextInt();
			xyz.nextLine();
			switch (choice) {
			case 1:
				xyz.nextLine();
				System.out.println("Enter username and password for admin");
				String username = xyz.nextLine();
				String password = xyz.nextLine();
				AdminLogin login = new AdminLogin();
				login.setPassword(password);
				login.setUsername(username);
				ValidateAdmin validateAdmin = new ValidateAdminImpl();
				boolean b = validateAdmin.verifyAdminLogin(login);
				if (b) {
					System.out.println("Admin Login Successfully.......");
					Adminhelper.startWorking();

				}

				else {
					System.out.println("Invalid Login");

				}
				break;

			case 2:
				System.out.println("Enter username and password for tenant");
				username = xyz.nextLine();
				password = xyz.nextLine();
				int userid = Serviceshelper.tenantService.isTenantValidate(username, password);
				if (userid != -1) {
					Serviceshelper.tenantService.setTenantLogin(userid);
					System.out.println("Login success.......");
					TenantHelper.startWorking(userid);
				} else {
					System.out.println("Login Failed");
				}
				System.out.println("Login user id" + userid);
				break;

			case 4:

				System.exit(0);
				break;

			default:
				System.out.println("Wrong chioice");
			}
		} while (true);

	}

}
