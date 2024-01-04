package cz.cvut.fit.stocedom.tjv.semestral.unit;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
import cz.cvut.fit.stocedom.tjv.semestral.service.UserService;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@SpringBootTest
public class CrudUserServiceUnitTest
{
   @Autowired
   private UserService userService;
   @MockBean
   private UserRepository userRepository;
   User user1;
   User user2;

   @BeforeEach
   void initData()
   {
      user1 = new User( "test1", "Mr", "Tester", LocalDate.of( 2002, 10, 31 ) );
      user2 = new User( "nekdo", "Nekdo", "Nikdo", LocalDate.of( 1999, 1, 1 ) );
   }

   @Test
   void createUser()
   {
      Mockito.when( userRepository.existsById( user1.getId() ) ).thenReturn( false );
      Mockito.when( userRepository.save( user1 ) ).thenReturn( user1 );
      Assertions.assertEquals( user1, userService.create( user1 ) );
      Mockito.verify( userRepository, Mockito.times( 1 ) ).save( Mockito.any() );
   }

   @Test
   void createDuplicateUser()
   {
      Mockito.when( userRepository.existsById( user1.getId() ) ).thenReturn( true );
      Assertions.assertThrows( IllegalArgumentException.class, ()->userService.create( user1 ) );
      Mockito.verify( userRepository, Mockito.never() ).save( Mockito.any() );
   }

   @Test
   void findUsers()
   {
      Mockito.when( userRepository.findById( user1.getId() ) ).thenReturn( Optional.of( user1 ) );
      Mockito.when( userRepository.findById( user2.getId() ) ).thenReturn( Optional.empty() );

      Assertions.assertEquals( Optional.of( user1 ), userService.readById( user1.getId() ) );
      Assertions.assertEquals( Optional.empty(), userService.readById( user2.getId() ) );

      Mockito.verify( userRepository, Mockito.times( 2 ) ).findById( Mockito.any() );
   }

   @Test
   void findAllUsers()
   {
      List<User> expected = Arrays.asList( user1, user2 );
      Mockito.when( userRepository.findAll() ).thenReturn( expected );

      Assertions.assertEquals( expected, userService.readAll() );

      Mockito.verify( userRepository, Mockito.times( 1 ) ).findAll();
   }
}
