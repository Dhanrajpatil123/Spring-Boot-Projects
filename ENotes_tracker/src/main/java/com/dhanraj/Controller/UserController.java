package com.dhanraj.Controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.dhanraj.entity.Note;
import com.dhanraj.entity.User;
import com.dhanraj.repository.UserRepository;
import com.dhanraj.service.NoteService;

import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("/user")
public class UserController {
	
	@Autowired
	private UserRepository userRepository;
	
	
	@Autowired
	private NoteService noteService;
	
	@ModelAttribute
	public User getUser(Principal principal, Model m) {
		String name = principal.getName();
	  
		User user = userRepository.findByEmail(name);
		m.addAttribute("user", user);
		
		return user;
		
	}
	

	@GetMapping("/view_notes")
	public String view_notes(Model m, Principal p ) {
		
		User user = getUser(p, m);
		
		List<Note> notes = noteService.getNoteByUser(user);
		
		m.addAttribute("noteList", notes);
		
		return "view_notes";
	}
	
	
	@GetMapping("/add_notes")
	public String add_notes() {
		return "add_notes";
	}
	
	
	@GetMapping("/edit_notes")
	public String edit_notes() {
		return "edit_notes";
	}
	
	
	
	@PostMapping("/savenotes")
	public String savenotes(@ModelAttribute Note notes, HttpSession session, Principal p, Model m) {
		
		notes.setDate(LocalDate.now());
		
		notes.setUser(getUser(p, m));
		
		Note saveNote = noteService.saveNote(notes);
		
		if (saveNote != null) {
			session.setAttribute("msg", "Note Save Successfully");
		}
		else {
			session.setAttribute("msg", "Something went wrong");
		}
		
		return "redirect:/user/add_notes";
	}
	
	
	
}
