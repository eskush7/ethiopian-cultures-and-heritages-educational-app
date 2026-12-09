package src;
public class Tradition extends CulturalItem {
    private String region;
    private String status;
    public Tradition(String name, String description, String imagePath, String region, String status) {
        super(name, description, imagePath, "Cultural Festivals");
        this.region = region;
        this.status = status;
    }
    public String getRegion() { return region; }
    public String getStatus() { return status; }
    @Override public void displayInfo() {
        System.out.println("Festival: " + name + " | Region: " + region);
    }
}
