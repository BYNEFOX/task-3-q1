public class Announchement {
    public String ID;
    public String city;
    public String brand;
    public String model;
    public String year;
    public String color;
    public String engineer;
    public String gearbox;
    public String transmitter;
    public Boolean isNew;
    public Boolean status;
    public String Country;

    @Override
    public String toString() {
        return "Announchement{" +
                "ID='" + ID + '\'' +
                ", city='" + city + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year='" + year + '\'' +
                ", color='" + color + '\'' +
                ", engineer='" + engineer + '\'' +
                ", gearbox='" + gearbox + '\'' +
                ", transmitter='" + transmitter + '\'' +
                ", isNew=" + isNew +
                ", status=" + status +
                ", Country='" + Country + '\'' +
                '}';
    }

    public Announchement(String ID, String city, String brand, String model, String year, String color, String engineer, String gearbox, String transmitter, Boolean isNew, Boolean status, String country) {
        this.ID = ID;
        this.city = city;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.engineer = engineer;
        this.gearbox = gearbox;
        this.transmitter = transmitter;
        this.isNew = isNew;
        this.status = status;
        Country = country;

    }
}