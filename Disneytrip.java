public class Disneytrip {
    private static int processFee = 67;
    private String travelerName; 
    private String destination;
    private int durationInDays;
    private boolean isFastpass;
    private double totalCost;
    private int tickets;


    public Disneytrip () {
    this.travelerName = "DefaultClient"; 
    this.destination = "Disneyworld";
    this.durationInDays = 6;
    this.isFastpass = false;
    this.totalCost = processFee * this.durationInDays;
    this.tickets = 4;
}
public Disneytrip(String name, String d, int di  , boolean fp, int t){
    this.travelerName = name;
    this.destination = d;
    this.durationInDays = di;
    this.isFastpass = fp; 
    this.totalCost = processFee * this.durationInDays;
    this.tickets = t;
    
}

    public String getName(){
    return travelerName;
    }

    public String getDestination(){
    return destination;
    }

    public int getDurationInDays(){
    return durationInDays;
    }

    public boolean getFastPass(){
    return isFastpass;
    }

    public double getTotalCost(){
    return totalCost;
    }

    public int getTickets(){
        return tickets;
    }

    

}//dont delete