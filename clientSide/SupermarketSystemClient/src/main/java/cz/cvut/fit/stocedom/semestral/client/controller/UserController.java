package cz.cvut.fit.stocedom.semestral.client.controller;

import cz.cvut.fit.stocedom.semestral.client.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.HttpClientErrorException;

@Controller
@RequestMapping( "/users" )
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
      return "users";
   }
}
