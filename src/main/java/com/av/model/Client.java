package com.av.model;

public class Client {

    private final int id;
    private final String nom;
    private final String email;
    private final String telephone;

    public Client(int id, String nom, String email, String telephone) {
        if (id <= 0) {
            throw new IllegalArgumentException("Invalid client ID");
        }
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Client name is required");
        }
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }

        this.id = id;
        this.nom = nom;
        this.email = email;
        this.telephone = telephone;
    }

    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }
}
