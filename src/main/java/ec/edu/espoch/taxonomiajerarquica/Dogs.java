/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.taxonomiajerarquica;

/**
 *
 * @author PC-02
 */
public class Dogs extends Canids {

    @Override
    public String getScientificName() {
        return "canis lupus familiaris";
    }

    @Override
    public String getSound() {
        return "barking";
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
