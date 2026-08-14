package org.techhub.repository;

import java.util.ArrayList;
import java.util.List;

import org.techhub.Model.AdminLogin;
import org.techhub.Model.UserModel;
import org.techhub.dbconfig.DbInitialize;

public class ValidateAdminRepoImpl extends DbInitialize implements ValidateAdminRepo {
	List<Object[]> complainList;
	List<UserModel> userList;

	@Override
	public boolean validateAdminLogin(AdminLogin login) {
		// TODO Auto-generated method stub

		try {
			this.complainList = new ArrayList<Object[]>();

			stmt = conn.prepareStatement("select * from adminlogin where username=? and password=?");
			stmt.setString(1, login.getUsername());
			stmt.setString(2, login.getPassword());
			rs = stmt.executeQuery();
			if (rs.next()) {
				return true;
			} else {
				return false;
			}

		} catch (Exception ex) {
			System.out.println("Error is " + ex);
		}
		return false;
	}

	@Override
	public List<Object[]> getAllPendingComplaints() {
		this.complainList = new ArrayList<Object[]>();
		try {
			stmt = conn.prepareStatement(
					"select tt.name, tt.contact,mr.title,mr.mdesc,mr.priority,mr.edate,mr.rid from ttuser tt inner join mrequest mr on tt.userid=mr.userid");
			rs = stmt.executeQuery();
			while (rs.next()) {
				Object obj[] = new Object[] { rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4),
						rs.getString(5), rs.getDate(6), rs.getInt(7) };
				this.complainList.add(obj);
			}
			return this.complainList;
		} catch (Exception ex) {
			System.out.println("Error is " + ex);
			return null;
		}
	}

	@Override
	public List<UserModel> getAllUsers() {
		try {
			this.userList = new ArrayList<UserModel>();
			stmt = conn.prepareStatement("Select * from ttuser");
			rs = stmt.executeQuery();
			while (rs.next()) {
				UserModel userModel = new UserModel();
				userModel.setUserId(rs.getInt(1));
				userModel.setName(rs.getString(2));
				userModel.setEmail(rs.getString(3));
				userModel.setContact(rs.getString(4));
				userModel.setContact(rs.getString(5));
				userModel.setSatatus(rs.getBoolean(7));
				this.userList.add(userModel);
			}
			return userList;
		} catch (Exception ex) {
			System.out.println("Error is " + ex);
		}
		return null;
	}

	public boolean isAllocateComplain(int userid, int compid) {
		try {
			stmt = conn.prepareStatement(
					"insert into assignTask (aid,rid,userid,assignat)values('0',?,?,(select curdate()))");
			stmt.setInt(1, compid);
			stmt.setInt(2, userid);
			int value = stmt.executeUpdate();
			return value > 0 ? true : false;
		} catch (Exception ex) {
			System.out.println("Error is" + ex);
			return false;
		}

	}

}
