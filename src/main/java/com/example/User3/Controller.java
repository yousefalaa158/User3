package com.example.User3;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/users")
@RestController
public class Controller {
@Autowired
private service service;
@PostMapping
public User3 adduser(User3 user3){
    return  service.adduser(user3);
}
@GetMapping("/{id}")
public User3 getbyid(@PathVariable int id){
    return service.getbyid(id);
}
@GetMapping("/{name}")
public User3 getbyname(@PathVariable String name){

    return  service.getbyusername(name);
}
@PutMapping
public User3 updateuser(User3 user3){
    return service.updateuser(user3);
}
@DeleteMapping("/{ id}")
public String deleteuser(@PathVariable int id)
{
    service.deleteuser(id);
    return "delete success";
}
@PostMapping("/{login}")
public String loggin( @PathVariable  String username ,@PathVariable String pass){
    return service.loggin(username,pass);
}

public List<User3> getall(){
return service.gatall();
}

}
