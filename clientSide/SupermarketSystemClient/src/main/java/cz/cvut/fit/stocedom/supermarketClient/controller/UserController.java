package cz.cvut.fit.stocedom.supermarketClient.controller;

import cz.cvut.fit.stocedom.supermarketClient.dto.UserDTO;
import cz.cvut.fit.stocedom.supermarketClient.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

import java.util.Optional;

@Controller
@RequestMapping( "/user" )
public class UserController
{
   private UserService userService;

   public UserController( UserService userService )
   {
      this.userService = userService;
   }

   @GetMapping
   public String listAll( Model model )
   {
      model.addAttribute( "allUsers", userService.readAll() );
      return "user";
   }

   @GetMapping( "/add" )
   public String showAddUserForm( Model model )
   {
      model.addAttribute( "user", new UserDTO() );
      return "adduser";
   }

   @PostMapping( "/add" )
   public String addUser( @ModelAttribute( "user" ) UserDTO user, Model model )
   {
      try
      {
         userService.create( user );
         return "redirect:/user";
      }
      catch( HttpClientErrorException.Conflict e )
      {
         model.addAttribute("errorMessage", "User already exists");
      }
      catch( HttpClientErrorException.BadRequest e )
      {
         model.addAttribute("errorMessage", "Invalid user data");
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute("errorMessage", "User contains bonds to entities that dont exist");
      }

      return "operror";
   }

   @GetMapping( "/edit/{id}" )
   public String showEditUserForm( @PathVariable String id, Model model )
   {
      Optional<UserDTO> userDTO = userService.readById( id );

      if( userDTO.isPresent() )
      {
         model.addAttribute( "user", userDTO.get() );
         return "edituser";
      }
      else
      {
         model.addAttribute( "errorMessage", "User not found" );
         return "operror";
      }
   }

   @PostMapping( "/edit/{id}" )
   public String editUser( @PathVariable String id, @ModelAttribute( "user" ) UserDTO user, Model model )
   {
      try
      {
         userService.update( id, user );
         return "redirect:/user";
      }
      catch( HttpClientErrorException.NotFound e )
      {
         model.addAttribute( "errorMessage", "Updated user not found" );
      }
      catch( HttpClientErrorException.UnprocessableEntity e )
      {
         model.addAttribute("errorMessage", "Updated user contains bonds to entities that dont exist");
      }

      return "operror";
   }

   @PostMapping("/delete/{id}")
   public String deleteUser( @PathVariable String id, Model model )
   {
      userService.delete(id);
      return "redirect:/user";
   }
}
