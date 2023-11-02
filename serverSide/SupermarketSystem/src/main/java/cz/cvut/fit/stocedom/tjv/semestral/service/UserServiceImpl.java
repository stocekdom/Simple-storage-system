package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CrudRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.OrderUPRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends CrudServiceImpl<User, String> implements UserService
{
   private UserRepository userRepository;
   private OrderUPRepository orderUPRepository;

   public UserServiceImpl( UserRepository userRepository, OrderUPRepository orderUPRepository )
   {
      this.userRepository = userRepository;
      this.orderUPRepository = orderUPRepository;
   }

   @Override
   protected CrudRepository<User, String> getRepository()
   {
      return userRepository;
   }
}
