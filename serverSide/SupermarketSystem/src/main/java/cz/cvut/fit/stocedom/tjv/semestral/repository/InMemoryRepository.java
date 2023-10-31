package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.MainEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class InMemoryRepository<T extends MainEntity<ID>, ID> implements CrudRepository<T, ID>
{
   private Map<ID, T> repository = new HashMap<>();

   @Override
   public T save( T entity )
   {
      return repository.put( entity.getId(), entity );
   }

   @Override
   public boolean existsById( ID id )
   {
      return repository.containsKey( id );
   }

   public Optional<T> findById( ID id )
   {
      return Optional.ofNullable( repository.get( id ) );
   }

   @Override
   public Iterable<T> findAll()
   {
      return repository.values();
   }

   @Override
   public void deleteById( ID id )
   {
      repository.remove( id );
   }
}