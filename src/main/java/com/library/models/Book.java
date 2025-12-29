package com.library.models;

public class Book {
    private String nome;
    private String autor;
    private int id;
    private static int contador = 0;
    Book(String nome, String autor){
        this.nome = nome;
        this.autor = autor;
        this.id = contador;
        contador++;
    }
    public String getNome(){
        return nome;
    }
    public int getAutor(){
        return id;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public void setAutor(String autor){
        this.autor = autor;
    }
}
