package cz.cvut.fit.stocedom.tjv.semestral.repository;

import java.util.HashMap;
import java.util.Map;

public class InMemoryRepository<T, ID> implements CrudRepository<T, ID>
{
   private Map<T,ID> repository = new HashMap<>();
   @Override
   public T save( T e )
   {
      return null;
   }

   @Override
   public boolean existsById( ID id )
   {
      return false;
   }

   @Override
   public Iterable<T> findAll()
   {
      return null;
   }

   @Override
   public void deleteById( ID id )
   {

   }
}