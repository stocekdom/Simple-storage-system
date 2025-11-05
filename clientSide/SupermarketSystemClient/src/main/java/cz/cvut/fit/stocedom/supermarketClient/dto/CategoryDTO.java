package cz.cvut.fit.stocedom.supermarketClient.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.ArrayList;
import java.util.Collection;

public class CategoryDTO
{
   private String categoryName;
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private String description;
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private Collection<String> productsInCategory = new ArrayList<>();

   public CategoryDTO()
   {
   }

   public CategoryDTO( String categoryName, String description, Collection<String> productsInCategory )
   {
      this.categoryName = categoryName;
      this.description = description;
      this.productsInCategory = ( productsInCategory == null ? new ArrayList<>() : productsInCategory );
   }

   public String getCategoryName()
   {
      return categoryName;
   }

   public void setCategoryName( String categoryName )
   {
      this.categoryName = categoryName;
   }

   public String getDescription()
   {
      return description;
   }

   public void setDescription( String description )
   {
      this.description = description;
   }

   public Collection<String> getProductsInCategory()
   {
      return productsInCategory;
   }

   public void setProductsInCategory( Collection<String> productsInCategory )
   {
      this.productsInCategory = productsInCategory;
   }
}
