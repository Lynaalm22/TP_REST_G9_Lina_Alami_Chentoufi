package org.example.tp_rest_g9.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public class User {

        private int id;
        private String nom;
        private String mail;
    }
