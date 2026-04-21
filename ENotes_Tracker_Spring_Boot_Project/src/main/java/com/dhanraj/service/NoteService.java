package com.dhanraj.service;

import java.util.List;

import com.dhanraj.entity.Note;
import com.dhanraj.entity.User;

public interface NoteService {
	
	public Note saveNote(Note note);
	
	public Note getNoteById(int id);
	
	public List<Note> getNoteByUser(User user);
	
	public Note updateNote(Note note);
	
	public boolean deleteNote(int id);

}
