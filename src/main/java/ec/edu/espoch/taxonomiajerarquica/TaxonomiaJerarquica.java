/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.taxonomiajerarquica;

/**
 *
 * @author PC-02
 */
public class TaxonomiaJerarquica {

    public static void main(String[] args) {
        Animal animalOne = new Dogs();
        Animal animalTwo = new Cats();
        Animal animalThree = new Lions();
        Animal animalFour = new Wolves();

        //Create Arrays
        Animal[] animals = new Animal[4];
        animals[0] = animalOne;
        animals[1] = animalTwo;
        animals[2] = animalThree;
        animals[3] = animalFour;

        for (int i = 0; i < animals.length; i++) {
            System.out.println("Name scientific: " + animals[i].getScientificName());
            System.out.println("Sound: " + animals[i].getSound());
            System.out.println("Food: " + animals[i].getFood());
            System.out.println("Habit: " + animals[i].getHabit());
        }

    }
}
