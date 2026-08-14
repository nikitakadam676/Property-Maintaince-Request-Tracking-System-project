package org.techhub.repository;

import java.util.List;

import org.techhub.Exception.PropertyNotefoundException;
import org.techhub.Model.PropertyModel;
import org.techhub.dbconfig.DbInitialize;
import java.util.*
;public class PropertyRepositoryImpl extends DbInitialize implements PropertyRepository {
List<PropertyModel> list;
	@Override
	public boolean isSaveProperty(PropertyModel model) {
		try {
			
			stmt=conn.prepareStatement("insert into addproperty (pid,name,address)values('0',?,?)");
			stmt.setString(1,model.getName());
			stmt.setString(2, model.getAddress());
			int value=stmt.executeUpdate();
			return value>0?true:false;
		}
		catch (Exception ex) {
			System.out.println("Error is"+ex);
			return false;
			
		}
		
	}

	@Override
	public List<PropertyModel> getAllProperties() {
		try {
			list=new ArrayList<PropertyModel>();
		stmt=conn.prepareStatement("Select * from addproperty");
		rs=stmt.executeQuery();
		while(rs.next()) {
		   PropertyModel model=new PropertyModel();
		   model.setPid(rs.getInt(1));
		   model.setName(rs.getString(2));
		   model.setAddress(rs.getString(3));
		   model.setStatus(rs.getBoolean(4));
		   list.add(model);
		}
		}
		catch(Exception ex) {
			System.out.println("Error is " +ex);
			
		}
		return list;
		}

	@Override
	public PropertyModel updateProperty(PropertyModel model) {
		try {
		stmt=conn.prepareStatement("update addproperty set name=?,address=? where pid=?");
		stmt.setString(1,model.getName());
		stmt.setString(2, model.getAddress());
		stmt.setInt(3,model.getPid());
		int value=stmt.executeUpdate();
		return value>0?model:null;
		}
		catch(Exception ex) {
			System.out.println("Error is "+ex);
		}
		return null;
	}

	@Override
	public boolean isDeleteProperty(int ProId) {
		try {
			stmt=conn.prepareStatement("delete from addproperty where pid=?");
			stmt.setInt(1, ProId);
			int value=stmt.executeUpdate();
			if(value>0) {
				return true;
				
			}
			throw new PropertyNotefoundException(ProId);
			
		} catch (PropertyNotefoundException ex) {
		 
			System.out.println("Exception ex" + ex.getErrorMsg());
		} catch (Exception ex) {
			
		}
		
		return false;
	}

}
