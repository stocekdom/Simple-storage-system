package cz.cvut.fit.stocedom.supermarketClient.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

public class ProductDTO
{
   private String productName;
   private Double pricePerUnitType;
   private String currency;
   private String unitType;
   private String manufacturer;
   private LocalDate lastUpdate;
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private Collection<String> productCategories = new ArrayList<>();
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private Collection<Long> ordersForProduct = new ArrayList<>();

   public ProductDTO()
   {
   }

   public ProductDTO( String productName, Double pricePerUnitType, String currency, String unitType, String manufacturer,
                      LocalDate lastUpdate, Collection<String> productCategories, Collection<Long> ordersForProduct )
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

   public Collection<String> getProductCategories()
   {
      return productCategories;
   }

   public void setProductCategories( Collection<String> productCategories )
   {
      this.productCategories = productCategories;
   }

   public Collection<Long> getOrdersForProduct()
   {
      return ordersForProduct;
   }

   public void setOrdersForProduct( Collection<Long> ordersForProduct )
   {
      this.ordersForProduct = ordersForProduct;
   }
}