package tn.esprit.gestionzoo.entities;

public class Zoo {
    private static final int MAX_ANIMALS = 25;
    private static final int nbrCages = 3;
    private Animal[] animals;
    private String name;
    private String city;
    private int animalCount = 0;

    private static final int MAX_AQUATICS = 10;
    private Aquatic[] aquaticAnimals = new Aquatic[MAX_AQUATICS];
    private int aquaticCount = 0;

    public Zoo() {
    }

    public Zoo(String name, String city) {
        animals = new Animal[nbrCages];
        setName(name);
        this.city = city;
    }

    public String getName() {
        return name; }
    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        } else {
            System.out.println("Error: the zoo name must not be empty.");
        }
    }

    public String getCity() {
        return city; }
    public void setCity(String city) {
        this.city = city; }

    public int getNbrCages() {
        return nbrCages; }
    public int getAnimalCount() {
        return animalCount; }
    public Animal[] getAnimals() {
        return animals; }

    public Aquatic[] getAquaticAnimals() {
        return aquaticAnimals; }
    public int getAquaticCount() {
        return aquaticCount; }

    public boolean isZooFull() {
        return animalCount >= MAX_ANIMALS || animalCount >= nbrCages;
    }



    public static Zoo compareZoo(Zoo z1, Zoo z2) {
        if (z1.animalCount >= z2.animalCount) {
            return z1;
        } else {
            return z2;
        }
    }

    public void displayZoo() {
        System.out.println("Zoo name : " + name);
        System.out.println("City     : " + city);
        System.out.println("Cages    : " + nbrCages);
    }

    @Override
    public String toString() {
        return "Zoo{name='" + name + "', city='" + city + "', nbrCages=" + nbrCages + "}";
    }

    public void addAnimal(Animal animal) throws ZooFullException {
        if (animal == null) {
            return;
        }
        if (isZooFull()) {
            throw new ZooFullException("The zoo is full, " + animal.getName() + " cannot be added.");
        }
        if (searchAnimal(animal) != -1) {
            return;
        }
        animals[animalCount] = animal;
        animalCount++;
    }

    public void displayAnimals() {
        System.out.println("Animals in " + name + ":");
        for (int i = 0; i < animalCount; i++) {
            System.out.println("  [" + i + "] " + animals[i]);
        }
    }

    public int searchAnimal(Animal animal) {
        for (int i = 0; i < animalCount; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                return i;
            }
        }
        return -1;
    }

    public boolean removeAnimal(Animal animal) {
        int index = searchAnimal(animal);
        if (index == -1) {
            return false;
        }
        for (int i = index; i < animalCount - 1; i++) {
            animals[i] = animals[i + 1];
        }
        animals[animalCount - 1] = null;
        animalCount--;
        return true;
    }

    public void addAquaticAnimal(Aquatic aquatic) {
        if (aquatic == null) {
            return;
        }
        if (aquaticCount >= MAX_AQUATICS) {
            System.out.println("No more room for aquatic animals.");
            return;
        }
        aquaticAnimals[aquaticCount] = aquatic;
        aquaticCount++;
    }

    public float maxPenguinSwimmingDepth() {
        float max = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                Penguin p = (Penguin) aquaticAnimals[i];
                if (p.getSwimmingDepth() > max) {
                    max = p.getSwimmingDepth();
                }
            }
        }
        return max;
    }

    public void displayNumberOfAquaticsByType() {
        int dolphins = 0;
        int penguins = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) {
                dolphins++;
            } else if (aquaticAnimals[i] instanceof Penguin) {
                penguins++;
            }
        }
        System.out.println("Dolphins: " + dolphins);
        System.out.println("Penguins: " + penguins);
    }
}