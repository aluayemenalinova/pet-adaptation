public class Adopter {
    private String name;
    private int age;
    private String phone;

    public Adopter(String name, int age, String phone) {
        this.name = name;
        this.age = age;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getPhone() {
        return phone;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public void displayInfo() {
        System.out.println("Adopter name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Phone: " + phone);
    }

    public void adoptPet(Pet pet) {
        if (!pet.isAdopted()) {
            pet.adoptPet();
            System.out.println(name + " adopted " + pet.getName());
        } else {
            System.out.println("Sorry, this pet is already adopted.");
        }
    }
}
