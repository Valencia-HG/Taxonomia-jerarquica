/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.taxonomiajerarquica;

/**
 *
 * @author PC-02
 */
public class Wolves extends Canids {

    @Override
    public String getScientificName() {
        return "canis lupus";
    }

    @Override
    public String getSound() {
        return "howling";
    }

    @Override
    public String getFood() {
        return "carnivorous";
    }

    @Override
    public String getHabit() {
        return "forest";
    }

}
