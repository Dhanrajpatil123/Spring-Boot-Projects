package com.dhanraj.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.entity.Note;
import com.dhanraj.entity.User;

public interface NotesRepository extends JpaRepository<Note, Integer>{

	
	public List<Note> findByUser(User user);
	
	
}
