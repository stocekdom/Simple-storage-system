package cz.cvut.fit.stocedom.tjv.semestral.controller.dto;

import cz.cvut.fit.stocedom.tjv.semestral.entities.Product;
import cz.cvut.fit.stocedom.tjv.semestral.entities.User;

import java.time.LocalDateTime;

public class OrderUPDTO
{
   private Long orderId;
   private LocalDateTime timeOfOrder;
   private Integer amount;
   private User orderedByUser;
   private Product orderedProduct;

   public OrderUPDTO( Long orderId, LocalDateTime timeOfOrder, Integer amount, User orderedByUser,
                      Product orderedProduct )
   {
      this.orderId = orderId;
      this.timeOfOrder = timeOfOrder;
      this.amount = amount;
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

   public User getOrderedByUser()
   {
      return orderedByUser;
   }

   public void setOrderedByUser( User orderedByUser )
   {
      this.orderedByUser = orderedByUser;
   }

   public Product getOrderedProduct()
   {
      return orderedProduct;
   }

   public void setOrderedProduct( Product orderedProduct )
   {
      this.orderedProduct = orderedProduct;
   }
}
