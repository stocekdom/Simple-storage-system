package cz.cvut.fit.stocedom.tjv.semestral.entities;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Objects;

@Entity
public class User implements MainEntity<String>
{
   @Id
   private String username;
   private String firstName;
   private String lastName;
   private LocalDate dateOfBirth;
   private String userEmail;
   private String phoneNumber;
   @OneToMany(mappedBy = "orderedByUser")
   private Collection<Order> orderedProducts;
   private int wage;
   //private Role userRole;
   //private Collection<Product> addedProducts;
   //private Collection<Category> addedCategories;

   @Override
   public String getId()
   {
      return username;
   }

   @Override
   public boolean equals( Object obj )
   {
      if( obj instanceof User u )
      {
         return Objects.equals( username, u.username );
      }
      else
      {
         return false;
      }
   }

   @Override
   public int hashCode()
   {
      return username == null ? 0 : username.hashCode();
   }

   public String getUsername()
   {
      return username;
   }

   public void setUsername( String username )
   {
      this.username = username;
   }

   public String getFirstName()
   {
      return firstName;
   }

   public void setFirstName( String firstName )
   {
      this.firstName = firstName;
   }

   public String getLastName()
   {
      return lastName;
   }

   public void setLastName( String lastName )
   {
      this.lastName = lastName;
   }

   public LocalDate getDateOfBirth()
   {
      return dateOfBirth;
   }

   public void setDateOfBirth( LocalDate dateOfBirth )
   {
      this.dateOfBirth = dateOfBirth;
   }

   public String getUserEmail()
   {
      return userEmail;
   }

   public void setUserEmail( String userEmail )
   {
      this.userEmail = userEmail;
   }

   public String getPhoneNumber()
   {
      return phoneNumber;
   }

   public void setPhoneNumber( String phoneNumber )
   {
      this.phoneNumber = phoneNumber;
   }

   public Collection<Order> getOrderedProducts()
   {
      return orderedProducts;
   }

   public void setOrderedProducts( Collection<Order> orderedProducts )
   {
      this.orderedProducts = orderedProducts;
   }

   public int getWage()
   {
      return wage;
   }

   public void setWage( int wage )
   {
      this.wage = wage;
   }
}
