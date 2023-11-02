package cz.cvut.fit.stocedom.tjv.semestral.entities;

import jakarta.persistence.*;

import java.util.Collection;
import java.util.Objects;

@Entity
public class Product implements MainEntity<Long>
{
   @Id
   @GeneratedValue
   private Long productId;
   private double pricePerUnitType;
   private String unitType;
   @ManyToMany
   private Collection<Category> productCategories;
   @OneToMany( mappedBy = "orderedProduct" )
   private Collection<OrderUP> ordersForProduct;

   @Override
   public Long getId()
   {
      return productId;
   }

   @Override
   public boolean equals( Object obj )
   {
      if( obj instanceof Product p )
      {
         return Objects.equals( productId, p.productId );
      }
      else
      {
         return false;
      }
   }

   @Override
   public int hashCode()
   {
      return productId == null ? 0 : productId.hashCode();
   }

   public Long getProductId()
   {
      return productId;
   }

   public void setProductId( Long productId )
   {
      this.productId = productId;
   }

   public double getPricePerUnitType()
   {
      return pricePerUnitType;
   }

   public void setPricePerUnitType( double pricePerUnitType )
   {
      this.pricePerUnitType = pricePerUnitType;
   }

   public String getUnitType()
   {
      return unitType;
   }

   public void setUnitType( String unitType )
   {
      this.unitType = unitType;
   }

   public Collection<Category> getProductCategories()
   {
      return productCategories;
   }

   public void setProductCategories( Collection<Category> productCategories )
   {
      this.productCategories = productCategories;
   }

   public Collection<OrderUP> getOrdersForProduct()
   {
      return ordersForProduct;
   }

   public void setOrdersForProduct( Collection<OrderUP> ordersForProduct )
   {
      this.ordersForProduct = ordersForProduct;
   }
}
