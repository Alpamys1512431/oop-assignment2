public class Device {
    private static int nextId = 1;

    private int id;
    private String model;
    private double price;
    private Battery battery;
    private Manufacturer manufacturer;

    public Device(String model, double price, Battery battery, Manufacturer manufacturer) {
        this.model = model;
        this.price = price;
        this.battery = battery;
        this.manufacturer = manufacturer;
        this.id = nextId++;
    }

    public Device(String model, double price) {
        this(model, price, new Battery(), new Manufacturer());
    }

    public int getId() {
        return id;
    }
    public String getModel() {
        return model;
    }
    public double getPrice() {
        return price;
    }
    public Battery getBattery() {
        return battery;
    }
    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Model: " + model + ", Price: " + price;
    }
}