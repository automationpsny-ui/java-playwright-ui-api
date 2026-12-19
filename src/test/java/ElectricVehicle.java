public class ElectricVehicle extends Vehicle{

    // OOps: Object oriented Programming
    //child class: ElectricVehicle
    //parent class: Vehicle

    String battery;
    String capability;
    boolean gas;
    String[] components;
//    String vin;//Array - This holds multiple value


    public String getBattery() {
        return battery;
    }

    public void setBattery(String battery) {
        this.battery = battery;
    }

    public String getCapability() {
        return capability;
    }

    public void setCapability(String capability) {
        this.capability = capability;
    }

    public boolean isGas() {
        return gas;
    }

    public void setGas(boolean gas) {
        this.gas = gas;
    }

    public String[] getComponents() {
        return components;
    }

    public void setComponents(String[] components) {
        this.components = components;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }


    //Class inheritance, properties of Class inheritance. OOPs (Object oriented programming)
//    -Constructor, getter and setter in constructor and their ussage,

    //How to implement super class's object
    public ElectricVehicle(String battery, String capability,
                           boolean gas, String[] components){

        this.battery = battery;
        this.capability = capability;
        this.gas = gas;
        this.components = components;
    }

    public ElectricVehicle(String battery, String capability,
                           boolean gas, String[] components, String vin){

        this.battery = battery;
        this.capability = capability;
        this.gas = gas;
        this.components = components;
        super.vin = vin;
    }

    public ElectricVehicle(){

    }



}
