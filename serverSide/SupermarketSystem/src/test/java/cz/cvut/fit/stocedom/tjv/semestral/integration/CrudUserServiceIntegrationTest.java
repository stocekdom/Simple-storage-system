package cz.cvut.fit.stocedom.tjv.semestral.integration;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
import cz.cvut.fit.stocedom.tjv.semestral.service.NullArgumentEntered;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class CrudUserServiceIntegrationTest
{
   @Autowired
   UserRepository userRepository;
   @Autowired
   UserService userService;

   User user1;
   User user2;
   User user3;
   User user4;
   User toDeleteAndUpdate;

   @BeforeEach
   void dataInit()
   {
      userRepository.deleteAll();
      user1 = new User( "test1", "Mr", "Tester", LocalDate.of( 2002, 10, 31 ) );
      user2 = new User( "nekdo", "Nekdo", "Nikdo", LocalDate.of( 1999, 1, 1 ) );
      user3 = new User( "user", "Mr", "User", LocalDate.of( 1954, 2, 2 ) );
      user4 = new User();
      toDeleteAndUpdate = new User( "user1", "Mr", "User1", LocalDate.of( 1954, 2, 2 ) );
      user4.setUsername( "wrong" );
      user4.setFirstName( "User" );
      userRepository.save( user2 );
      userRepository.save( user3 );
      userRepository.save( toDeleteAndUpdate );
   }

   @Test
   void addAndRead()
   {
      User res = userService.create( user1 );
      Assertions.assertEquals( user1, res );

      Optional<User> search = userService.readById( user1.getId() );
      Assertions.assertFalse( search.isEmpty() );
      Assertions.assertEquals( user1, search.get() );
   }

   @Test
   void readUnknownUser()
   {
      Optional<User> res = userService.readById( "" );
      Assertions.assertTrue( res.isEmpty() );
   }

   @Test
   void addDuplicateUser()
   {
      Assertions.assertThrows( IllegalArgumentException.class, ()->userService.create( user2 ) );
   }

   @Test
   void invalidUserAttributes()
   {
      Assertions.assertThrows( NullArgumentEntered.class, ()->userService.create( user4 ) );
   }

   @Test
   void readAllUsers()
   {
      Assertions.assertEquals( List.of( user2, user3, toDeleteAndUpdate ), userService.readAll() );
   }

   @Test
   void deleteUser()
   {
      Optional<User> res = userService.readById( toDeleteAndUpdate.getId() );
      Assertions.assertEquals( toDeleteAndUpdate, res.get() );

      userService.deleteById( toDeleteAndUpdate.getId() );
      Optional<User> search = userService.readById( toDeleteAndUpdate.getId() );
      Assertions.assertTrue( search.isEmpty() );
   }

   @Test
   void updateUser()
   {
      Assertions.assertThrows( IllegalArgumentException.class, ()->userService.update( "", toDeleteAndUpdate ) );
      toDeleteAndUpdate.setLastName( "New Name" );
      userService.update( toDeleteAndUpdate.getId(), toDeleteAndUpdate );
      Optional<User> search = userService.readById( toDeleteAndUpdate.getId() );

      Assertions.assertFalse( search.isEmpty() );
      Assertions.assertEquals( toDeleteAndUpdate.getLastName(), search.get().getLastName() );
   }

   @Test
   void updateUserUsername()
   {
      toDeleteAndUpdate.setUsername( "New username" );
      toDeleteAndUpdate.setFirstName( "New name" );
      userService.update( "user1", toDeleteAndUpdate );

      Optional<User> res1 = userService.readById( "user1" );
      Optional<User> res2 = userService.readById( toDeleteAndUpdate.getId() );

      Assertions.assertTrue( res1.isEmpty() );
      Assertions.assertFalse( res2.isEmpty() );
      Assertions.assertEquals( toDeleteAndUpdate.getId(), res2.get().getId() );
      Assertions.assertEquals( toDeleteAndUpdate.getFirstName(), res2.get().getFirstName() );
   }
}
