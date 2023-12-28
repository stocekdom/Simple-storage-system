package cz.cvut.fit.stocedom.tjv.semestral.entities;

import com.fasterxml.jackson.annotation.JsonInclude;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import jakarta.persistence.*;

import java.util.Collection;
import java.util.Objects;

// TODO add more attributes to all entities
@Entity
public class Category implements MainEntity<String>
{
   @Id
   @Column( nullable = false )
   private String categoryName;
   @JsonInclude( JsonInclude.Include.NON_NULL )
   private String description;
   @ManyToMany( mappedBy = "productCategories" )
   @JsonInclude( JsonInclude.Include.NON_NULL )
   private Collection<Product> productsInCategory;

   public Category()
   {
   }

   public Category( String categoryName )
   {
      this.categoryName = categoryName;
   }

   public Category( String categoryName, String description, Collection<Product> productsInCategory )
   {
      this.categoryName = categoryName;
      this.description = description;
      this.productsInCategory = productsInCategory;
   }

   @Override
   public String getId()
   {
      return categoryName;
   }

   @Override
   public void validate()
   {
      if( categoryName == null )
      {
         throw new NullArgumentEntered(
               "Null argument when creating catagory (" + categoryName + ", " + description + ")" );
      }
   }

   @Override
   public String toString()
   {
      StringBuilder message = new StringBuilder( "Category: " ).append( categoryName );

      if( description != null )
      {
         message.append( "( Description: " ).append( description ).append( " )" );
      }
      return message.toString();
   }

   @Override
   public boolean equals( Object obj )
   {
      if( obj instanceof Category c )
      {
         return Objects.equals( categoryName, c.categoryName );
      }
      else
      {
         return false;
      }
   }

   @Override
   public int hashCode()
   {
      return categoryName == null ? 0 : categoryName.hashCode();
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

   public Collection<Product> getProductsInCategory()
   {
      return productsInCategory;
   }

   public void setProductsInCategory(
         Collection<Product> productsInCategory )
   {
      this.productsInCategory = productsInCategory;
   }
}
