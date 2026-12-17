public class Shelter {

    private String name;
    private String address;
    private int availablePets;

    public Shelter(String name, String address, int availablePets) {
        this.name = name;
        this.address = address;
        this.availablePets = availablePets;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public int getAvailablePets() {
        return availablePets;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setAvailablePets(int availablePets) {
        this.availablePets = availablePets;
    }

    public void displayInfo() {
        System.out.println("Shelter name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Available pets: " + availablePets);
    }


    public void decreaseAvailablePets() {
        if (availablePets > 0) {
            availablePets--;
            System.out.println("One pet has been adopted");
        } else {
            System.out.println("No pets available");
        }
    }



}