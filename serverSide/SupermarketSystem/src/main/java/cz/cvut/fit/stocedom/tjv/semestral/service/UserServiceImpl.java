package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import cz.cvut.fit.stocedom.tjv.semestral.repository.CrudRepository;
import cz.cvut.fit.stocedom.tjv.semestral.repository.UserRepository;

public class UserServiceImpl extends CrudServiceImpl<User,String> implements UserService
{
   private UserRepository userDatabase;

   public UserServiceImpl( UserRepository otherUserDatabase )
   {
      this.userDatabase = otherUserDatabase;
   }

   @Override
   protected CrudRepository<User, String> getRepository()
   {
      return userDatabase;
   }
}
