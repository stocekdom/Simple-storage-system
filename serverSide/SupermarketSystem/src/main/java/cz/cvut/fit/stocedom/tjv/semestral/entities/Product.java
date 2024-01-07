package cz.cvut.fit.stocedom.tjv.semestral.entities;

import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Objects;

@Entity
public class Product implements MainEntity<String>
{
   @Id
   @Column( nullable = false )
   private String productName;
   @Column( nullable = false )
   private Double pricePerUnitType;
   @Column( nullable = false )
   private String currency;
   @Column( nullable = false )
   private String unitType;
   @Column( nullable = false )
   private String manufacturer;
   @UpdateTimestamp
   @Column( nullable = false )
   private LocalDate lastUpdate;
   @ManyToMany( fetch = FetchType.LAZY )
   private Collection<Category> productCategories = new ArrayList<>();
   @OneToMany( mappedBy = "orderedProduct", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY )
   private Collection<OrderUP> ordersForProduct = new ArrayList<>();

   public Product()
   {
   }

   public Product( String productName, Double pricePerUnitType, String currency, String unitType, String manufacturer )
   {
      this.productName = productName;
      this.pricePerUnitType = pricePerUnitType;
      this.currency = currency;
      this.unitType = unitType;
      this.manufacturer = manufacturer;
   }

   public Product( String productName, Double pricePerUnitType, String currency, String unitType, String manufacturer,
                   LocalDate lastUpdate, Collection<Category> productCategories, Collection<OrderUP> ordersForProduct )
   {

      this.productName = productName;
      this.pricePerUnitType = pricePerUnitType;
      this.currency = currency;
      this.unitType = unitType;
      this.manufacturer = manufacturer;
      this.lastUpdate = lastUpdate;
      this.productCategories = ( productCategories == null ? new ArrayList<>() : productCategories );
      this.ordersForProduct = ( ordersForProduct == null ? new ArrayList<>() : ordersForProduct );
   }

   @Override
   public String getId()
   {
      return productName;
   }

   @Override
   public void validate() throws NullArgumentEntered
   {
      if( productName == null || pricePerUnitType == null || currency == null || unitType == null )
      {
         throw new NullArgumentEntered(
               "Null argument when creating product (" + productName + ", " + pricePerUnitType + ", " + currency + ", " + unitType + ")" );
      }
   }

   @Override
   public String toString()
   {
      StringBuilder message = new StringBuilder( "Product: " ).
            append( productName ).append( ", Price: " ).append( pricePerUnitType ).append( currency ).
            append( "/ " ).append( unitType ).append( ", Manufacturer: " ).append( manufacturer );

      return message.toString();
   }

   @Override
   public boolean equals( Object obj )
   {
      if( obj instanceof Product p )
      {
         return Objects.equals( productName, p.productName );
      }
      else
      {
         return false;
      }
   }

   @Override
   public int hashCode()
   {
      return productName == null ? 0 : productName.hashCode();
   }

   public String getProductName()
   {
      return productName;
   }

   public void setProductName( String productName )
   {
      this.productName = productName;
   }

   public Double getPricePerUnitType()
   {
      return pricePerUnitType;
   }

   public void setPricePerUnitType( Double pricePerUnitType )
   {
      this.pricePerUnitType = pricePerUnitType;
   }

   public String getCurrency()
   {
      return currency;
   }

   public void setCurrency( String currency )
   {
      this.currency = currency;
   }

   public String getUnitType()
   {
      return unitType;
   }

   public void setUnitType( String unitType )
   {
      this.unitType = unitType;
   }

   public String getManufacturer()
   {
      return manufacturer;
   }

   public void setManufacturer( String manufacturer )
   {
      this.manufacturer = manufacturer;
   }

   public LocalDate getLastUpdate()
   {
      return lastUpdate;
   }

   public void setLastUpdate( LocalDate lastUpdate )
   {
      this.lastUpdate = lastUpdate;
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
