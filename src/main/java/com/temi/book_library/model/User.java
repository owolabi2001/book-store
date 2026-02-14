package com.temi.book_library.model;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class User extends  BaseModel{
    public  User(String email, String password, Long id){
        this.email = email;
        this.password = password;
        this.setId(id);
    }

    public User(){}

    private String email;

    private  String password;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "profile_id", referencedColumnName = "id")
    @JsonManagedReference
    private  Profile profile;

}
