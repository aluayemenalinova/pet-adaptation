
public class Main {

    public static void main(String[] args) {

        Pet pet1 = new Pet("Kesha", "Dog", 2, false);
        Pet pet2 = new Pet("Martin", "Cat", 1, false);
        Pet pet3 = new Pet("Kiki", "Dog", 4, false);

        Adopter adopter1 = new Adopter("Ariadna", 20, "+77001532786");
        Adopter adopter2 = new Adopter("Merey", 25, "+77001234567");

        Shelter shelter1 = new Shelter(
                "Happy Paws",
                "Astana, Kazakhstan",
                3
        );

        System.out.println(" PET INFORMATION ");

        pet1.displayInfo();
        System.out.println();

        pet2.displayInfo();
        System.out.println();

        pet3.displayInfo();

        System.out.println("\n ADOPTER INFORMATION ");

        adopter1.displayInfo();
        adopter2.displayInfo();

        System.out.println("\n SHELTER INFORMATION ");

        shelter1.displayInfo();

        System.out.println("\n ADOPTION PROCESS ");

        adopter1.adoptPet(pet1);
        shelter1.decreaseAvailablePets();

        System.out.println("\nUpdated pet information:");
        pet1.displayInfo();

        System.out.println("\n  COMPARISON ");

        if (pet1.getAge() > pet2.getAge()) {
            System.out.println(pet1.getName() + " is older than " + pet2.getName());
        } else if (pet1.getAge() < pet2.getAge()) {
            System.out.println(pet2.getName() + " is older than " + pet1.getName());
        } else {
            System.out.println("Both pets have the same age.");
        }
    }
}
