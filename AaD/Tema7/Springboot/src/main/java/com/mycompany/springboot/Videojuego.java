/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.springboot;

/**
 *
 * @author Usuario
 */
public class Videojuego {

    public long id;
    public String titulo;
    public String plataforma;
    public String genero;
    public double precio;
    public int stock;
    
    public Videojuego() {
    }
    
    public Videojuego(long id, String titulo, String plataforma, String genero, double precio, int stock) {
        this.id = id;
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.precio = precio;
        this.stock = stock;
    }
    
    public long getId() {
        return id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public String getPlataforma() {
        return plataforma;
    }
    
    public String getGenero() {
        return genero;
    }
    
    public double getPrecio() {
        return precio;
    }
    
    public int getStock() {
        return stock;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }
    
    public void setGenero(String genero) {
        this.genero = genero;
    }
    
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    /*La diferencia entre un constructor, un getter y un setter es que el 
    constructor crea el objeto y le da sus valores iniciales al nacer, el 
    getter permite consultar el valor de un atributo sin alterarlo, y el 
    setter sirve para modificar ese valor después de que el objeto ya ha 
    sido creado.*/
    
    @Service
    @RequestMapping
    public class VideojuegoService() {
        
        @GetMapping
        public String listarVideojuegos() {
            return "Videojuego: Id: " + id + ", Título: " + titulo + ", Plataforma: " + plataforma 
                    + ", Género: " + genero + ", Precio: " + precio + " y Stock: " + stock;
        }
        
        
        public long buscarPorId(long id) {
            return ;
        }
        
        public String guardar(Videojuego videojuego) {
            return "Se ha registrado el videojuego: " + videojuego;
        }
        
        public String actualizar(Long id, Videojuego videojuego) {
            
        }
    }
}
