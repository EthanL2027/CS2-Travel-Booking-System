public class Disneytrip {
    private static int processFee = 67;
    private String travelerName; 
    private String destination;
    private int durationInDays;
    private boolean isfastpass;
    private double totalCost;


    public Disneytrip (String n, String t, int p) {
    this.travelerName = "DefaultClient"; 
    this.destination = "Disneyworld";
    this.durationInDays = 6;
    this.isFastpass = false;
    this.totalCost = processFee * this.durationInDays;
}
public DisneyTrip(String name, String destination, int duration, boolean fastpass){
    this.travelerName = name;
    this.totalCost = processFee * this.durationInDays;
}
}//dont delete