package com.examly.springapp.Service;

import com.examly.springapp.Model.*;
import com.examly.springapp.Repository.*;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class newentityservice {
    @Autowired
    private newentityrepo nrepo;

    public newentity add(newentity en){
        return nrepo.save(en);
    }

    public List<newentity> getAll() {
        return nrepo.findAll();
    }


}
