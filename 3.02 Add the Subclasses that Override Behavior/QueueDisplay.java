import java.io.PrintStream;

public class QueueDisplay {
   public QueueDisplay() {
   }

   public static void showCurrent(QueueManager var0) {
      QueueTicket var1 = var0.getCurrentlyServing();
      System.out.println("\n===== CURRENT QUEUE =====");
      if (var1 == null) {
         System.out.println("No customer is currently being served.");
      } else {
         PrintStream var10000 = System.out;
         String var10001 = var1.getQueueNumber();
         var10000.println("Now serving: " + var10001 + " (" + var1.getLane() + ") - " + var1.getCustomer().getName());
      }

   }

   public static void showAll(QueueManager var0) {
      System.out.println("\n===== QUEUE LIST =====");
      if (var0.getAllTickets().isEmpty()) {
         System.out.println("No queue records yet.");
      } else {
         for(QueueTicket var2 : var0.getAllTickets()) {
            System.out.println(var2);
         }

      }
   }
}
