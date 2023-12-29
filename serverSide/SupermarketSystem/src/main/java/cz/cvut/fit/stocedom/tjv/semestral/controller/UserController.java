package cz.cvut.fit.stocedom.tjv.semestral.controller;

import cz.cvut.fit.stocedom.tjv.semestral.controller.converter.UserDTOConvertor;
import cz.cvut.fit.stocedom.tjv.semestral.controller.dto.UserDTO;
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

import java.util.Collection;
import java.util.Optional;

@RestController
@RequestMapping( value = "/user", produces = MediaType.APPLICATION_JSON_VALUE )
public class UserController
{
   private final UserService userService;
   private final UserDTOConvertor userDTOConvertor;

   public UserController( UserService userService, UserDTOConvertor userDTOConvertor )
   {
      this.userService = userService;
      this.userDTOConvertor = userDTOConvertor;
   }

   @PostMapping
   @ApiResponses( { @ApiResponse( responseCode = "409", description = "Duplicate username" ),
         @ApiResponse( responseCode = "400", description = "Null argument entered in non-nullable field", content = @Content ),
         @ApiResponse( responseCode = "200", description = "User created successfully" ) } )
   public UserDTO create( @RequestBody UserDTO user )
   {
      try
      {
         return userDTOConvertor.toDTO( userService.create( userDTOConvertor.toEntity( user ) ) );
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

   @PutMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "User not found" ),
         @ApiResponse( responseCode = "200", description = "User updated successfully" ) } )
   public void update( @PathVariable String id, @RequestBody UserDTO user )
   {
      try
      {
         userService.update( id, userDTOConvertor.toEntity( user ) );
      }
      catch( IllegalArgumentException e )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }
   }

   // TODO ask if delete should return 404 if user is not in database
   @DeleteMapping( "/{id}" )
   @ResponseStatus( HttpStatus.NO_CONTENT )
   public void deleteById( @PathVariable( "id" ) String username )
   {
      userService.deleteById( username );
   }

   @GetMapping( "/{id}" )
   @ApiResponses( { @ApiResponse( responseCode = "404", description = "User not found" ),
         @ApiResponse( responseCode = "200", description = "User found successfully" ) } )
   public UserDTO readUser( @PathVariable( "id" ) String username )
   {
      Optional<User> user = userService.readById( username );

      if( user.isEmpty() )
      {
         throw new ResponseStatusException( HttpStatus.NOT_FOUND );
      }

      return userDTOConvertor.toDTO( user.get() );
   }

   @GetMapping
   @ApiResponses( { @ApiResponse( responseCode = "200", description = "Returned all users" ) } )
   public Collection<UserDTO> readAllUsers()
   {
      Collection<User> result = userService.readAll();
      return result == null ? null : result.stream().map( userDTOConvertor::toDTO ).toList();
   }
}
