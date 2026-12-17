
public class Pet {
    private String name;
    private String species;
    private int age;
    private boolean isAdopted;

    public Pet(String name, String species, int age, boolean isAdopted) {
        this.name = name;
        this.species = species;
        this.age = age;
        this.isAdopted = isAdopted;
    }

    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getAge() {
        return age;
    }

    public boolean isAdopted() {
        return isAdopted;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setAdopted(boolean isAdopted) {
        this.isAdopted = isAdopted;
    }

    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Species: " + species);
        System.out.println("Age: " + age);
        System.out.println("Adopted: " + isAdopted);
    }

    public void adoptPet() {
        isAdopted = true;
        System.out.println(name + " has been adopted!");
    }
}


