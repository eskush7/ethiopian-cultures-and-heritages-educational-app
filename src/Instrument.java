package src;
public class Instrument extends CulturalItem {
    private String material;
    public Instrument(String name, String description, String imagePath, String material) {
        super(name, description, imagePath, "Instruments");
        this.material = material;
    }
    public String getMaterial() { return material; }
    @Override public void displayInfo() {
        System.out.println("Instrument: " + name + " | Material: " + material);
    }
}
