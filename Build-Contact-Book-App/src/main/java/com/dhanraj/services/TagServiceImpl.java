package com.dhanraj.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanraj.model.Tag;
import com.dhanraj.repository.TagRepository;


@Service
public class TagServiceImpl implements TagService{
	
	 	@Autowired
	    private TagRepository tagRepository;

	    @Override
	    public List<Tag> getAllTags() {
	        return tagRepository.findAll();
	    }
	    

}
