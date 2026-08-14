package org.techhub.helper;

import java.util.*;
import java.util.Scanner;

import org.techhub.Model.MaintainceModel;

public class TenantHelper {

	public static void startWorking(int userid) {
		boolean b = false;
		do {
			Scanner xyz = new Scanner(System.in);
			System.out.println("1: Send Request for maintaince");
			int choice = xyz.nextInt();
			xyz.nextLine();
			switch (choice) {
			case 1:
				System.out.println("enter title");
				String title = xyz.nextLine();
				System.out.println("Enter description ");
				String desc = xyz.nextLine();
				System.out.println("Enter priority");
				String priority = xyz.nextLine();
				MaintainceModel model = new MaintainceModel();
				model.setUserid(userid);
				model.setTitle(title);
				model.setDescription(desc);
				model.setPriority(priority);
				boolean result = Serviceshelper.tenantService.isRegisterComplain(model);
				if (result) {
					System.out.println("Complain Registered Successfully...");

				} else {
					System.out.println("some problem is there..");

				}
				break;
			case 2:
				break;
			case 8:
				b=true;
				break;
			}
			if (b) {
				break;
			}
		} while (true);
	}
}
