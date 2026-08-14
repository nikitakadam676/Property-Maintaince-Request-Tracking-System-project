package org.techhub.repository;

import java.util.ArrayList;
import java.util.List;

import org.techhub.Model.MaintainceModel;
import org.techhub.dbconfig.DbInitialize;

public class TenantRepositoryImpl extends DbInitialize implements TenantRepository {
List<Object[]> complainList = new ArrayList<Object[]>();
	@Override
	public int isTenantValidate(String username, String password) {

		try {
			stmt = conn.prepareStatement("select * from ttuser where email=? and password=? and role='tenant'");
			stmt.setString(1, username);
			stmt.setString(2, password);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return -1;

			}

		} catch (Exception ex) {
			System.out.println("Error is" + ex);
			return 0;

		}

	}

	@Override
	public boolean isRegisterComplain(MaintainceModel model) {
		try {
			stmt = conn.prepareStatement(
					"insert into mrequest (rid, userid,title,mdesc,priority,edate)values('0',?,?,?,?,(select curdate()))");
			stmt.setInt(1, model.getUserid());
			stmt.setString(2, model.getTitle());
			stmt.setString(3, model.getDescription());
			stmt.setString(4, model.getPriority());
			return stmt.executeUpdate() > 0 ? true : false;

		} catch (Exception ex) {
			System.out.println("Error is" + ex);
			return false;
		}

	}
}
