/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/licenseprivatedefault.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.taxonomiajerarquica;

/**
 *
 * @author PC-02
 */
public abstract class Animal {

    private String sounds;
    private String food;
    private String habit;
    private String scientificName;

    public abstract String getScientificName();

    public abstract String getSound();

    public abstract String getFood();

    public abstract String getHabit();

}
