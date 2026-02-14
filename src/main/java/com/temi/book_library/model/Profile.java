package com.temi.book_library.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@NoArgsConstructor
public class Profile extends  BaseModel {
    public  Profile( String fristName, Long id){
        this.fristName = fristName;
        this.setId(id);
    }


    private String fristName;

    @Column(nullable = true)
    private String lastName;

    @Column(nullable = true)
    private String bio;

    @Column(nullable = true)
    private String phoneNumber;

    @Column(nullable = true)
    private String picture;
}
