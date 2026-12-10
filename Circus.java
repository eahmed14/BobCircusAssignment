import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
    }


    // Add building
    public void addBuilding(Building building) {
        buildings.add(building);
    }

    // Display all buildings
    public void displayAllBuildings() {
        for (Building b : buildings) {
            System.out.println(b);
        }
    }

    // Add person
    public void addPerson(Person person) {
        persons.add(person);
    }

    // Display all persons
    public void displayAllPersons() {
        for (Person p : persons) {
            System.out.println(p);
        }
    }

    // Add animal
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    // Display all animals
    public void displayAllAnimals() {
        for (Animal a : animals) {
            System.out.println(a);
        }
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public List<Person> getPersons() {
        return persons;
    }

    public List<Building> getBuildings() {
        return buildings;
    }

    // Selection sort to sort animals by age
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIdx).getAge()) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIdx));
                animals.set(minIdx, temp);
            }
        }
    }

    // Selection sort to sort animals by name
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getName().compareToIgnoreCase(animals.get(minIdx).getName()) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIdx));
                animals.set(minIdx, temp);
            }
        }
    }

    // Search for an animal by name
    public void searchAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println("Animal found: " + a);
                return;
            }
        }
        System.out.println("Animal not found: " + name);
    }

}