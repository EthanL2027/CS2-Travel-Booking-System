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

    public String getTravelerName(){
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


    public void setTravelerName(String newTravelerName) {
        this.travelerName = newTravelerName;
    }
    public void setDestination(String newDestination) {
        this.destination = newDestination;
    }
    public void setDurationInDays(int newDurationInDays){
        this.durationInDays = newDurationInDays;
    }
    public void setIsFastPass(boolean newIsFastPass){
            this.isFastpass = newIsFastPass;
    }
    public void setTickets(int newTickets){
            this.tickets = newTickets;
    }


    public String toString() {
  String itinerary = "-----------------------------------------\n" +
                     "        Disney Itinerary         \n" +
                     "-----------------------------------------\n" +
                     "GUEST NAME:    " + travelerName + "\n" +
                     "DESTINATION:   " + destination + "\n" +
                     "STAY DURATION: " + durationInDays + " Nights\n" +
                     "FAST PASS: " + isFastpass + "  \n" +
                     "-----------------------------------------\n" +
                     "TOTAL COST:  $" + totalCost + ".00\n" +
                     "-----------------------------------------\n" +
                     "  Thank you for booking with Disney! \n";
  return itinerary;  
}



    public void setTotalCost(){
        this.totalCost = processFee * this.durationInDays; 
    }

}//dont delete