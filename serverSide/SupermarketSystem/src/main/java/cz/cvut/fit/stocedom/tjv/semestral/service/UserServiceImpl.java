package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;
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
