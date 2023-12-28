package cz.cvut.fit.stocedom.tjv.semestral.entities;

import com.fasterxml.jackson.annotation.JsonInclude;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Objects;

@Entity
@Table( name = "userdata" )
public class User implements MainEntity<String>
{
   @Id
   @Column( nullable = false )
   private String username;
   @Column( nullable = false )
   private String firstName;
   @Column( nullable = false )
   private String lastName;
   @Column( nullable = false )
   private LocalDate dateOfBirth;
   @JsonInclude( JsonInclude.Include.NON_NULL )
   private String userEmail;
   @JsonInclude( JsonInclude.Include.NON_NULL )
   private String phoneNumber;
   @JsonInclude( JsonInclude.Include.NON_DEFAULT )
   private Integer wage = 0;
   @OneToMany( mappedBy = "orderedByUser" )
   private Collection<OrderUP> createdOrders;

   //private Role userRole;
   //private Collection<Product> addedProducts;
   //private Collection<Category> addedCategories;
   // REGISTRATION DATE
   public User()
   {
   }

   public User( String username, String firstName, String lastName, LocalDate dateOfBirth )
   {
      this.username = username;
      this.firstName = firstName;
      this.lastName = lastName;
      this.dateOfBirth = dateOfBirth;
   }

   public User( String username, String firstName, String lastName, LocalDate dateOfBirth, String userEmail,
                String phoneNumber, Integer wage, Collection<OrderUP> createdOrders )
   {
      this.username = username;
      this.firstName = firstName;
      this.lastName = lastName;
      this.dateOfBirth = dateOfBirth;
      this.userEmail = userEmail;
      this.phoneNumber = phoneNumber;
      this.wage = wage;
      this.createdOrders = createdOrders;
   }

   @Override
   public String toString()
   {
      StringBuilder message = new StringBuilder( "User: " ).append( username ).append( ", Firstname: " )
            .append( firstName ).append( ", Surname: " ).append( lastName ).append( ", D.O.B: " ).append( dateOfBirth );

      if( wage != null )
      {
         message.append( ", Wage: " ).append( wage );
      }
      if( phoneNumber != null )
      {
         message.append( ", Phone: " ).append( phoneNumber );
      }
      if( userEmail != null )
      {
         message.append( ", Email: " ).append( userEmail );
      }
      return message.toString();
   }

   @Override
   public String getId()
   {
      return username;
   }

   @Override
   public void validate() throws NullArgumentEntered
   {
      if( username == null || firstName == null || lastName == null || dateOfBirth == null )
      {
         throw new NullArgumentEntered( "Null argument when creating user (" + username + ", "
               + firstName + ", " + lastName + ", " + dateOfBirth + ")" );
      }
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

   public int getWage()
   {
      return wage;
   }

   public void setWage( Integer wage )
   {
      this.wage = wage;
   }

   public Collection<OrderUP> getCreatedOrders()
   {
      return createdOrders;
   }

   public void setCreatedOrders( Collection<OrderUP> createdOrders )
   {
      this.createdOrders = createdOrders;
   }
}
