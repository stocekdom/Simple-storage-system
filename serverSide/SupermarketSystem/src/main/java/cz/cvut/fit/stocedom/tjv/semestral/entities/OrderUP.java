package cz.cvut.fit.stocedom.tjv.semestral.entities;

import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class OrderUP implements MainEntity<Long>
{
   @Id
   @GeneratedValue( strategy = GenerationType.IDENTITY )
   private Long orderId = -1L;
   @CreationTimestamp
   @Column( nullable = false )
   private LocalDateTime timeOfOrder;
   @Column( nullable = false )
   private Integer amount;
   @Column( nullable = false )
   private String currency;
   @Column( nullable = false )
   private Double totalPrice;
   @ManyToOne( optional = false, fetch = FetchType.EAGER )
   private User orderedByUser;
   @ManyToOne( optional = false, fetch = FetchType.EAGER )
   private Product orderedProduct;

   public OrderUP()
   {
   }

   public OrderUP( LocalDateTime timeOfOrder, Integer amount, String currency, Double totalPrice, User orderedByUser,
                   Product orderedProduct )
   {
      this.timeOfOrder = timeOfOrder;
      this.amount = amount;
      this.currency = currency;
      this.totalPrice = totalPrice;
      this.orderedByUser = orderedByUser;
      this.orderedProduct = orderedProduct;
   }

   public OrderUP( Long orderId, LocalDateTime timeOfOrder, Integer amount, String currency, Double totalPrice,
                   User orderedByUser,
                   Product orderedProduct )
   {
      this.orderId = orderId;
      this.timeOfOrder = timeOfOrder;
      this.amount = amount;
      this.currency = currency;
      this.totalPrice = totalPrice;
      this.orderedByUser = orderedByUser;
      this.orderedProduct = orderedProduct;
   }

   @Override
   public Long getId()
   {
      return orderId;
   }

   @Override
   public void validate() throws NullArgumentEntered
   {
      if( amount == null || orderedByUser == null || orderedProduct == null || totalPrice == null || currency == null )
      {
         throw new NullArgumentEntered( "Null argument when creating order (" + timeOfOrder + ", "
               + amount + System.lineSeparator() + "Buyer: " + orderedByUser + System.lineSeparator()
               + "Product: " + orderedProduct + ")" );
      }
   }

   @Override
   public String toString()
   {
      StringBuilder message = new StringBuilder( "Order: " ).append( orderId ).append( ", Total price: " )
            .append( totalPrice ).append( " " ).append( currency ).append( ", Time: " )
            .append( timeOfOrder ).append( System.lineSeparator() ).append( "For: " ).append( orderedProduct.getId() )
            .append( ", Amount: " ).append( amount ).append( System.lineSeparator() ).append( "By user: " )
            .append( orderedByUser.getId() );
      return message.toString();
   }

   public boolean equals( Object obj )
   {
      if( obj instanceof OrderUP o )
      {
         return ( Objects.equals( amount, o.amount ) && Objects.equals( orderedByUser, o.orderedByUser )
               && Objects.equals( orderedProduct, o.orderedProduct ) );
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

   public Integer getAmount()
   {
      return amount;
   }

   public void setAmount( int amount )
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
