
package com.examly.springapp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.examly.springapp.Model.*;
import com.examly.springapp.Service.*;
import com.examly.springapp.Repository.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.*;


@RestController
@RequestMapping("/newentity")
public class newentitycontroller {
    @Autowired
    private newentityservice nser;
    @Autowired
    private newentityrepo nrepo;

    @PostMapping("/add")
    public newentity addnew(newentity en) {
        return nser.add(en);
    }

    @GetMapping("/get")
    public List<newentity> getAll() {
        return nser.getAll();
    }
    
    @DeleteMapping("/del/{id}")
    public String deletenew(@PathVariable int id){
        nrepo.deleteById(id);
        return "Success";
    }


}
