package com.example.User3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class service {
    @Autowired
    private UserRepo userRepo;

    public User3 adduser(User3 user3){
        return userRepo.save(user3);
    }
public User3 getbyid(int id){
return userRepo.findById(id).orElseThrow(( )-> new RuntimeException("not found"));

}
public User3 getbyusername(String name){
        return userRepo.findbyuusername(name).orElseThrow(()-> new RuntimeException("notfound"));

}
public User3 updateuser(User3 user3){
        User3 user4 = getbyid(user3.getId());
        user4.setFirstName(user3.getFirstName());
        user4.setLastName(user3.getLastName());
        user4.setUsername(user3.getUsername());
        user4.setPassword(user3.getPassword());
        user4.setEmail(user3.getEmail());
        user4.setPhoneNumber(user3.getPhoneNumber());
        return userRepo.save(user4);

    }
public void deleteuser(int id){

        User3 user3 = getbyid(id);
        userRepo.delete(user3);
}

public String loggin (String username,String pass) {
    User3 user3 = getbyusername(username);
    if (user3.getPassword().equals(pass)) {
        return "Login successful";
    } else {
        throw new RuntimeException("Invalid password");
    }
}
public List<User3> gatall(){
        return userRepo.findByIsDeletedFalse();

}


}
