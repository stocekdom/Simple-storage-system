package cz.cvut.fit.stocedom.tjv.semestral.entities;

import jakarta.persistence.*;
import java.util.Collection;
import java.util.Objects;

@Entity
public class Category implements MainEntity<String>
{
   @Id
   private String categoryName;
   private String description;
   @ManyToMany( mappedBy = "productCategories" )
   private Collection<Product> productsInCategory;

   @Override
   public String getId()
   {
      return categoryName;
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
