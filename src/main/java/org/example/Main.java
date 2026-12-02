package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Aquatic;
import tn.esprit.gestionzoo.entities.Dolphin;
import tn.esprit.gestionzoo.entities.Food;
import tn.esprit.gestionzoo.entities.InvalidAgeException;
import tn.esprit.gestionzoo.entities.Penguin;
import tn.esprit.gestionzoo.entities.Terrestrial;
import tn.esprit.gestionzoo.entities.Zoo;
import tn.esprit.gestionzoo.entities.ZooFullException;

public class Main {
    public static void main(String[] args) {
        try {
            Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
            Animal pingu = new Animal("Spheniscidae", "Pingu", 4, false);
            Animal giraffe = new Animal("Giraffidae", "Melman", 6, true);
            Animal panda = new Animal("Ursidae", "Po", 8, true);

            Zoo myZoo = new Zoo("Safari Park", "Sousse");
            Zoo zoo2 = new Zoo("Tunis Zoo", "Tunis");

            Animal[] toAdd = {elephant, pingu, giraffe, panda};
            for (Animal a : toAdd) {
                try {
                    myZoo.addAnimal(a);
                } catch (ZooFullException e) {
                    System.out.println(e.getMessage());
                } finally {
                    System.out.println("Number of animals: " + myZoo.getAnimalCount());
                }
            }

            try {
                zoo2.addAnimal(panda);
            } catch (ZooFullException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Number of animals: " + zoo2.getAnimalCount());
            }

            myZoo.displayAnimals();

            System.out.println("Remove elephant      : " + myZoo.removeAnimal(elephant));
            System.out.println("Remove elephant again: " + myZoo.removeAnimal(elephant));

            System.out.println("Is myZoo full? " + myZoo.isZooFull());
            System.out.println("Bigger zoo: " + Zoo.compareZoo(myZoo, zoo2).getName());

            try {
                elephant.setAge(-5);
            } catch (InvalidAgeException e) {
                System.out.println(e.getMessage());
            }

            myZoo.setName("");

            Terrestrial terrestrial = new Terrestrial();
            Dolphin dolphin = new Dolphin();
            Penguin penguin = new Penguin();

            Terrestrial terrestrial2 = new Terrestrial("Felidae", "Leo", 5, true, 4);
            Dolphin dolphin2 = new Dolphin("Delphinidae", "Flipper", 8, true, "Ocean", 35.5f);
            Penguin penguin2 = new Penguin("Spheniscidae", "Pingu", 4, false, "Antarctic", 120.0f);

            System.out.println(terrestrial2);
            System.out.println(dolphin2);
            System.out.println(penguin2);

            myZoo.addAquaticAnimal(dolphin2);
            myZoo.addAquaticAnimal(penguin2);

            for (int i = 0; i < myZoo.getAquaticCount(); i++) {
                myZoo.getAquaticAnimals()[i].swim();
            }

            Penguin penguin3 = new Penguin("Spheniscidae", "Skipper", 6, false, "Antarctic", 200.0f);
            myZoo.addAquaticAnimal(penguin3);
            System.out.println("Max penguin depth: " + myZoo.maxPenguinSwimmingDepth());
            myZoo.displayNumberOfAquaticsByType();

            Dolphin d1 = new Dolphin("Delphinidae", "Flipper", 8, true, "Ocean", 35.5f);
            Dolphin d2 = new Dolphin("Delphinidae", "Flipper", 8, true, "Ocean", 40f);
            Penguin p1 = new Penguin("Spheniscidae", "Flipper", 8, false, "Ocean", 100f);

            System.out.println(d1.equals(d2));
            System.out.println(d1 == d2);
            System.out.println(d1.equals(dolphin2));

            Aquatic aquaticTest = new Dolphin("Delphinidae", "Flipper", 8, true, "Ocean", 35.5f);
            Penguin penguinTest = new Penguin("Spheniscidae", "Pingu", 4, false, "Antarctic", 120.0f);
            Terrestrial terrestrialTest = new Terrestrial("Felidae", "Leo", 5, true, 4);

            aquaticTest.eatMeat(Food.MEAT);
            aquaticTest.eatMeat(Food.PLANT);

            penguinTest.eatMeat(Food.MEAT);

            terrestrialTest.eatMeat(Food.MEAT);
            terrestrialTest.eatPlant(Food.PLANT);
            terrestrialTest.eatPlantAndMeet(Food.BOTH);
            terrestrialTest.eatPlant(Food.MEAT);

            Animal bad = new Animal("Test", "Bad", -3, true);

        } catch (InvalidAgeException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}