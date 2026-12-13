// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QueueTicket {
   private final String queueNumber;
   private final Customer customer;
   private final String lane;
   private final LocalDateTime createdAt;
   private String status;

   public QueueTicket(String var1, Customer var2, String var3) {
      this.queueNumber = Validation.requireText(var1, "Queue number");
      if (var2 == null) {
         throw new IllegalArgumentException("Customer is required.");
      } else {
         this.customer = var2;
         this.lane = Validation.validLane(var3);
         this.createdAt = LocalDateTime.now();
         this.status = "WAITING";
      }
   }

   public String getQueueNumber() {
      return this.queueNumber;
   }

   public Customer getCustomer() {
      return this.customer;
   }

   public String getLane() {
      return this.lane;
   }

   public String getStatus() {
      return this.status;
   }

   public void setStatus(String var1) {
      this.status = Validation.validStatus(var1);
   }

   @Override
   public String toString() {
      String var10000 = this.queueNumber;
      return var10000 + " | " + this.lane + " | " + this.customer.getName() + " | " + this.status + " | " + this.createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
   }
}
