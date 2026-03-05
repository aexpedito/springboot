package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="tb_usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(unique = true)
    private String email;

    public Usuario(){

    }

    public Usuario(String name, String email){
        this.name = name;
        this.email = email;
    }

    public Usuario(String name, String email, Long id){
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return name;
    }

    public void setName(String name){
        this.name = name;;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;;
    }
}
