public class Device {
    private static int nextId = 1;

    private int id;
    private String model;
    private double price;
    private Battery battery;
    private Manufacturer manufacturer;

    public Device(String model, double price, int batteryMAh, Manufacturer manufacturer) {
        setModel(model);
        setPrice(price);
        this.battery = new Battery(batteryMAh);
        this.manufacturer = manufacturer;
        this.id = nextId++;
    }

    public Device(String model, double price) {
        this(model, price, 4000, new Manufacturer());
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
    public int getBatteryLevel() {
        return battery.getLevel(); //delegation
    }
    public Manufacturer getManufacturer() {
        return manufacturer;
    }

    private void setModel(String model) {
        if(model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model must not be empty");
        }
        this.model = model;
    }

    public void setPrice(double price) {
        if(!Double.isFinite(price) || price < 0) {
            throw new IllegalArgumentException("Price must be a positive number");
        }
        this.price = price;
    }
    @Override
    public String toString() {
        return "ID: " + id + ", Model: " + model + ", Price: " + price;
    }
}