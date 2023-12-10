package cz.cvut.fit.stocedom.tjv.semestral.controller;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Optional;

@RestController
@RequestMapping( value = "/user", produces = MediaType.APPLICATION_JSON_VALUE )
public class UserController
{
   private UserService userService;

   public UserController( UserService userService )
   {
      this.userService = userService;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate username" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field", content = @Content ),
         @ApiResponse( responseCode = "200", description = "User created successfully" ) } )
   public User create( @RequestBody User user )
   {
      try
      {
         User u = userService.create( user );
         System.out.println( u.toString() );
         return u;
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.CONFLICT );
      }
      catch( NullArgumentEntered e )
      {
         throw new ResponseStatusException( HttpStatus.BAD_REQUEST );
      }
   }

   @GetMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "User not found" ),
         @ApiResponse( responseCode = "200", description = "User found successfully" ) } )
   public User readUser( @PathVariable( "id" ) String username )
   {
      Optional<User> user = userService.readById( username );

      if( user.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
      System.out.println( user.get().toString() );

      return user.get();
   }
}
