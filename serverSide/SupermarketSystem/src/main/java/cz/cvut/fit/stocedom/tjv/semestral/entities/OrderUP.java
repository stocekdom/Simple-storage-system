package cz.cvut.fit.stocedom.tjv.semestral.entities;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class OrderUP implements MainEntity<Long>
{
   @Id
   @GeneratedValue
   private Long orderId;
   private LocalDateTime timeOfOrder;
   private int amount;
   @ManyToOne
   private User orderedByUser;
   @ManyToOne
   private Product orderedProduct;

   @Override
   public Long getId()
   {
      return orderId;
   }

   public boolean equals( Object obj )
   {
      if( obj instanceof OrderUP o )
      {
         return Objects.equals( orderId, o.orderId );
      }
      else
      {
         return false;
      }
   }

   @Override
   public int hashCode()
   {
      return orderId == null ? 0 : orderId.hashCode();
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

   public int getAmount()
   {
      return amount;
   }

   public void setAmount( int amount )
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
