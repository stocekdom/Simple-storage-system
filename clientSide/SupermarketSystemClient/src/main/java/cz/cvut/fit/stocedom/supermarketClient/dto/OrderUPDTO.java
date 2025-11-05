package cz.cvut.fit.stocedom.supermarketClient.dto;
import java.time.LocalDateTime;

public class OrderUPDTO
{
   private Long orderId = -1L;
   private LocalDateTime timeOfOrder;
   private Integer amount;
   private String currency;
   private Double totalPrice;
   private String orderedByUser;
   private String orderedProduct;

   public OrderUPDTO()
   {
   }

   public OrderUPDTO( Integer amount, String orderedByUser, String orderedProduct )
   {
      this.amount = amount;
      this.orderedByUser = orderedByUser;
      this.orderedProduct = orderedProduct;
   }

   public OrderUPDTO( LocalDateTime timeOfOrder, Integer amount, String currency, Double totalPrice, String orderedByUser,
                      String orderedProduct )
   {
      this.timeOfOrder = timeOfOrder;
      this.amount = amount;
      this.currency = currency;
      this.totalPrice = totalPrice;
      this.orderedByUser = orderedByUser;
      this.orderedProduct = orderedProduct;
   }

   public OrderUPDTO( Long orderId, LocalDateTime timeOfOrder, Integer amount, String currency, Double totalPrice,
                      String orderedByUser, String orderedProduct )
   {
      this.orderId = orderId;
      this.timeOfOrder = timeOfOrder;
      this.amount = amount;
      this.currency = currency;
      this.totalPrice = totalPrice;
      this.orderedByUser = orderedByUser;
      this.orderedProduct = orderedProduct;
   }

   public Long getOrderId()
   {
      return orderId;
   }

   public void setOrderId( Long orderId )
   {
      this.orderId = orderId;
   }

   public LocalDateTime getTimeOfOrder()
   {
      return timeOfOrder;
   }

   public void setTimeOfOrder( LocalDateTime timeOfOrder )
   {
      this.timeOfOrder = timeOfOrder;
   }

   public Integer getAmount()
   {
      return amount;
   }

   public void setAmount( Integer amount )
   {
      this.amount = amount;
   }

   public String getCurrency()
   {
      return currency;
   }

   public void setCurrency( String currency )
   {
      this.currency = currency;
   }

   public Double getTotalPrice()
   {
      return totalPrice;
   }

   public void setTotalPrice( Double totalPrice )
   {
      this.totalPrice = totalPrice;
   }

   public String getOrderedByUser()
   {
      return orderedByUser;
   }

   public void setOrderedByUser( String orderedByUser )
   {
      this.orderedByUser = orderedByUser;
   }

   public String getOrderedProduct()
   {
      return orderedProduct;
   }

   public void setOrderedProduct( String orderedProduct )
   {
      this.orderedProduct = orderedProduct;
   }
}
