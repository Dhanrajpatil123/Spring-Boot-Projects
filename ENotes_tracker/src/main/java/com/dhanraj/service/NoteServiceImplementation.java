package com.dhanraj.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.entity.Note;
import com.dhanraj.entity.User;
import com.dhanraj.repository.NotesRepository;

@Service
public class NoteServiceImplementation implements NoteService{

	@Autowired
	private NotesRepository notesRepository;
	
	@Override
	public Note saveNote(Note note) {
		
		return notesRepository.save(note);
	}

	@Override
	public Note getNoteById(int id) {
		
		return notesRepository.findById(id).get();
	}

	@Override
	public List<Note> getNoteByUser(User user) {
		
		return notesRepository.findByUser(user);
	}

	@Override
	public Note updateNote(Note note) {
		
		return notesRepository.save(note);
	}

	
	@Override
	public boolean deleteNote(int id) {
		
		Note note = notesRepository.findById(id).get();
		
		if (note != null) {
			notesRepository.delete(note);
			return true;
		}
		
		
		return false;
	}

	
	
}
