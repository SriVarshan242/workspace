package com.examly.springapp.Service;

import com.examly.springapp.Model.*;
import com.examly.springapp.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DanceClassService {

    @Autowired
    private DanceClassRepository danceClassRepository;

    public DanceClass createClass(DanceClass danceClass) {
        return danceClassRepository.save(danceClass);
    }

    public List<DanceClass> getAllClasses() {
        return danceClassRepository.findAll();
    }

    public Optional<DanceClass> getClassById(Long id) {
        return danceClassRepository.findById(id);
    }

    public DanceClass updateClass(DanceClass updatedClass) {
        return danceClassRepository.save(updatedClass);
    }

    public void deleteClass(Long id) {
        danceClassRepository.deleteById(id);
    }
}
