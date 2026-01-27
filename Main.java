import java.util.Scanner;

public class Main {

   public static void main(String []args) {
      Disneytrip trip1 = new Disneytrip("Defualt client", "Disney world", 6, false, 4 );
   System.out.println(trip1);

   Scanner input = new Scanner(System.in);
   // LOOP for booking trips with client input 
   boolean continueBooking = true; // flag to control loop
   while (continueBooking){
      // 1. Call static bookTravel method to create object
      Disneytrip currentTrip = bookTrip(input);
      // 2. Display the object's details
      System.out.println(currentTrip);
      // 3. Ask user if they want to continue booking
      System.out.println("Do you want to book another Disney trip? (y/n)");
      String response = input.nextLine();
      if ( response.equals("n") ){
         continueBooking = false; // stop the loop
      }
   }

   trip1.setDurationInDays(10);
   System.out.println(trip1);

   trip1.setTotalCost();
   System.out.println(trip1);
   } // end main method

   // Methods don't have to just be for object classes!
   // Write a reusable process for creating objects 
   public static Disneytrip bookTrip(Scanner scan){
      // 1. Create a blank travel object
      Disneytrip newTrip = new Disneytrip();

      // 2. Ask client for details
      System.out.println("What is your name?");
      String clientName = scan.nextLine();
      System.out.println("What parks do you want to go to? (ex. Epcot, Magic kingdom, hollywood studios, animal kingdom)");
      String clientDestination = scan.nextLine();
      System.out.println("How many days?");
      int clientDuration = scan.nextInt();
      System.out.println("Are you buying a fast pass? Type true or false");
      boolean clientFastpass = scan.nextBoolean();
      System.out.println("How many tickets are you buying?");
      int ticketAmount = scan.nextInt();
      // reset the scanner fix:
      scan.nextLine();


      // 3. Call mutator methods (setters) to update the object
      newTrip.setTravelerName(clientName);
      newTrip.setDestination(clientDestination);
      newTrip.setDurationInDays(clientDuration);
      newTrip.setIsFastPass(clientFastpass);
      newTrip.setTickets(ticketAmount);
      newTrip.setTotalCost(); // calculate total trip cost


      // 4. Return the completed travel object
      return newTrip;
   }

   
} // end Main lass
