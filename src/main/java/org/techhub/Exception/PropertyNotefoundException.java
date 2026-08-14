package org.techhub.Exception;

public class PropertyNotefoundException extends RuntimeException{
    int id;
	public PropertyNotefoundException(int x) {
		id=x;
		}
	public String getErrorMsg() {
		return "Property not found using this"+id;
	}
}

