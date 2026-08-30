package com.bookstore.jpa.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import java.io.Serializable;
import java.util.UUID;

@Entity
@Table(name="TB_BOOK")
public class BookModel implements Serializable {

    private static final long serialVercionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    @Column(nullable = false, unique = true)
    private String title;

    @ManyToOne//(fech = fechType.LAZY)
    @JoinColumn(name = "publisher_id")
    private PublisherModel publisher;//Vai ser uma relação manyToOne

    public UUID getId(){
        return id;
    }

    public void setId(UUID id){
        this.id = id;

    }

    public String getTitle(){
        return title;
    }
    public void setTitle(String title ){
        this.title=title;

    }

}
