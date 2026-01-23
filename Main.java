public class Main {

   public static void main(String []args) {
      Disneytrip trip1 = new Disneytrip("Defualt client", "Disney world", 6, false, 4 );
   System.out.println(trip1);

   trip1.setDurationInDays(10);
   System.out.println(trip1);

   trip1.setTotalCost();
   System.out.println(trip1);
   }

   
   
}
