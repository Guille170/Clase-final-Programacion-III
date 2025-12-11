package com.usal;

import com.google.gson.Gson;

public class Main {
    public static void main(String[] args) {
        
        Persona persona = new Persona("Guillermo", "Calvo Fernández", 20, "uasini@gmail.com");
        Gson gson = new Gson();

        String json = gson.toJson(persona);

        System.out.println(json);
    }
}

