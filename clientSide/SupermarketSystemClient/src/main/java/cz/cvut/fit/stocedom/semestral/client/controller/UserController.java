package cz.cvut.fit.stocedom.semestral.client.controller;

import cz.cvut.fit.stocedom.semestral.client.dto.UserDTO;
import cz.cvut.fit.stocedom.semestral.client.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
   public String addUser( @ModelAttribute( "user" ) UserDTO user )
   {
      userService.create( user );
      return "redirect:/user";
   }
}
