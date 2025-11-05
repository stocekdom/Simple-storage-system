package cz.cvut.fit.stocedom.supermarketClient.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;

public class UserDTO
{
   private String username;
   private String firstName;
   private String lastName;
   @DateTimeFormat( pattern = "yyyy-MM-dd" )
   private LocalDate dateOfBirth;
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private String userEmail;
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private String phoneNumber;
   @JsonInclude( JsonInclude.Include.NON_DEFAULT )
   private Integer wage = 0;
   @JsonInclude( JsonInclude.Include.NON_EMPTY )
   private Collection<Long> createdOrders = new ArrayList<>();

   public UserDTO()
   {
   }

   public UserDTO( String username, String firstName, String lastName, LocalDate dateOfBirth, String userEmail,
                   String phoneNumber, Integer wage, Collection<Long> createdOrders )
   {
      this.username = username;
      this.firstName = firstName;
      this.lastName = lastName;
      this.dateOfBirth = dateOfBirth;
      this.userEmail = userEmail;
      this.phoneNumber = phoneNumber;
      this.wage = ( wage == null ? 0 : wage );
      this.createdOrders = ( createdOrders == null ? new ArrayList<>() : createdOrders );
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

   public Integer getWage()
   {
      return wage;
   }

   public void setWage( Integer wage )
   {
      this.wage = wage;
   }

   public Collection<Long> getCreatedOrders()
   {
      return createdOrders;
   }

   public void setCreatedOrders( Collection<Long> createdOrders )
   {
      this.createdOrders = createdOrders;
   }
}
