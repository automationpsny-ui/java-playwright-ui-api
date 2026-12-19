public class Vehicle {

    // data -variables and action - methods
    private String brand;
    private String color;
    private String model;
    private int year;
    String vin;

    //Constructor-purpose is to initialize the value/variables, so that we can create object later
    //it gets the same name as the class name

    public String getColor() {
        return color;
    }

    public int getYear() {
        return year;
    }
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }
    public void setYear(int year) {
        this.year = year;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Vehicle(String brand, String color, String model, int year){
    this.brand = brand;
    this.color=color;
    this.model=model;
    this.year =year;
}
    public Vehicle(){
    }

    public Vehicle(String brand, String color, String model){
        this.brand = brand;
        this.color=color;
        this.model=model;
    }

    public void introduceYourVehicle() {
        System.out.println("Brand is " + getBrand() + ", Color is " + getColor()
                + ", Model is " + getModel());
    }

}
