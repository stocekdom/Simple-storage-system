package cz.cvut.fit.stocedom.supermarket.service;

import cz.cvut.fit.stocedom.supermarket.entities.User;
import cz.cvut.fit.stocedom.supermarket.repository.UserRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends CrudServiceImpl<User, String> implements UserService
{
   private UserRepository userRepository;

   public UserServiceImpl( UserRepository userRepository )
   {
      this.userRepository = userRepository;
   }

   @Override
   protected JpaRepository<User, String> getRepository()
   {
      return userRepository;
   }
}
