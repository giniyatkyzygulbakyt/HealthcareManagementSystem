public class Hospital {
    private String name;
    private String city;
    private int numberOfBeds;

    public Hospital(String name, String city, int numberOfBeds) {
        this.name = name;
        this.city = city;
        this.numberOfBeds = numberOfBeds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    public void printInfo() {
        System.out.println("Hospital name: " + name);
        System.out.println("City: " + city);
        System.out.println("Number of beds: " + numberOfBeds);
    }
}
