package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class UserServiceImpl extends CrudServiceImpl<User, String> implements UserService
{
   private UserRepository userRepository;

   public UserServiceImpl( UserRepository userRepository )
   {
      this.userRepository = userRepository;
   }
/*
   @Override
   public Collection<OrderUP> findCreateOrdersByUsername( String username )
   {
      return userRepository.findById( username ).get().getCreatedOrders();
   }
*/
   @Override
   protected CrudRepository<User, String> getRepository()
   {
      return userRepository;
   }
}
