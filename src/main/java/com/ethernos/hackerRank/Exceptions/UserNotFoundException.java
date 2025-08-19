package com.ethernos.hackerRank.Exceptions;

public class UserNotFoundException extends RuntimeException {

	public UserNotFoundException(Long id) {
		super("User with this "+ id +" doesn't exist"); 
	}
}
