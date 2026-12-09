package src;
public class Kingdom extends CulturalItem {
    private String period;
    public Kingdom(String name, String description, String imagePath, String period) {
        super(name, description, imagePath, "Historical Places");
        this.period = period;
    }
    public String getPeriod() { return period; }
    @Override public void displayInfo() {
        System.out.println("Historical: " + name + " | Period: " + period);
    }
}
