package org.techhub.repository;

import java.util.List;

import org.techhub.Model.UserModel;
import org.techhub.dbconfig.DbInitialize;

public class UserRepositoryImpl extends DbInitialize implements UserRepository {

	@Override
	public boolean isAddNewUser(UserModel model) {
		try {
			stmt=conn.prepareStatement("insert into ttuser values('0',?,?,?,?,?,?)");
			stmt.setString(1,model.getName());
			stmt.setString(2, model.getEmail());
			stmt.setString(3,model.getContact());
			stmt.setString(4,model.getRole());
			stmt.setString(5, model.getPassword());
			stmt.setBoolean(6,model.isSatatus());
			return stmt.executeUpdate()>0?true:false;
			
			
			
			
		}
		catch(Exception ex) {
			System.out.println("Error is"+ ex);
			
		}
		return false;
	}

	@Override
	public List<UserModel> getAllTenants() {
		// TODO Auto-generated method stub
		return null;
	}

}
