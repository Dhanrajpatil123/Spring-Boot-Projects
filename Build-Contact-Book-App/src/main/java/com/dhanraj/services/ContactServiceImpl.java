package com.dhanraj.services;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.Contact;
import com.dhanraj.model.Tag;
import com.dhanraj.repository.ContactRepository;
import com.dhanraj.repository.TagRepository;

@Service
public class ContactServiceImpl implements ContactService{

	
	
	@Autowired
	private ContactRepository contactRepository;
	
	
	@Autowired
	private TagRepository tagRepository;
	
	
	@Override
	public Contact savContact(Contact contact) {
		
		Set<Tag> savedTags = contact.getTags().stream()
	            .map(tag -> tagRepository.findByName(tag.getName())
	                    .orElseGet(() -> tagRepository.save(Tag.builder().name(tag.getName()).build())))
	            .collect(Collectors.toSet());
	        contact.setTags(savedTags);
		 
		return contactRepository.save(contact);
	}
	
	

	@Override
	public List<Contact> getContactsByUserId(Long userId) {
		 
		return contactRepository.findByUserId(userId);
	}
	
	

	@Override
	public Contact updatedContact(Long id, Contact updatedContact) {
		 
		return contactRepository.findById(id).map(existing -> {
            existing.setName(updatedContact.getName());
            existing.setEmail(updatedContact.getEmail());
            existing.setPhone(updatedContact.getPhone());
            existing.setUserId(updatedContact.getUserId());

            Set<Tag> savedTags = updatedContact.getTags().stream()
                .map(tag -> tagRepository.findByName(tag.getName())
                        .orElseGet(() -> tagRepository.save(Tag.builder().name(tag.getName()).build())))
                .collect(Collectors.toSet());
            existing.setTags(savedTags);

            return contactRepository.save(existing);
        }).orElseThrow(() -> new RuntimeException("Contact not found"));
	}

	
	
	@Override
	public void deleteContact(Long id) {
		 
		contactRepository.deleteById(id);
	}

	
	
	
}
