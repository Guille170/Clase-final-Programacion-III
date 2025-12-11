package com.usal;

/**
 * Clase POJO que almacena la informacion de una persona
 */
public class Persona {
    
    private String nombre;
    private String apellidos;
    private int edad;
    private String email;

    /**
     * Constructor de la clase persona
     * @param nombre
     * @param apellidos
     * @param edad
     * @param email
     */
    public Persona(String nombre, String apellidos, int edad, String email) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.email = email;
    }

    /**
     * Este es un método factory para la clase persona.
     * @param delimitedString String separado por delimitadores que contiene los campos nombre, apellidos, edad y email en ese orden.
     * @param delimiter El delimitador que separa los campos del String
     * @return Una instancia de clase persona
     * @throws IllegalArgumentException Si el numero de campos es incorrecto
     * @throws NumberFormatException Si el campo edad no es un numero entero
     */
    public static Persona createPersona(String delimitedString, String delimiter) throws IllegalArgumentException, NumberFormatException {
        String chunks[] = delimitedString.split(delimiter);

        if(chunks.length != 4) {
            throw new IllegalArgumentException("Error numero de argumentos");
        } else {
                int edad = Integer.parseInt(chunks[2]);
                return new Persona(chunks[0], chunks[1], edad, chunks[3]);
        }
        
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getApellidos() {
        return apellidos;
    }
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    
}
