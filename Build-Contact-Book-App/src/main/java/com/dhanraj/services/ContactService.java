package com.dhanraj.services;

import java.util.List;

import com.dhanraj.model.Contact;

public interface ContactService {

	Contact savContact(Contact contact);
	
	List<Contact> getContactsByUserId(Long userId);
	
	Contact updatedContact(Long id, Contact updatedContact);
	
	void deleteContact(Long id);
	
}
