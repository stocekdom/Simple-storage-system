package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.MainEntity;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public abstract class CrudServiceImpl<T extends MainEntity<ID>, ID> implements CrudService<T, ID>
{
   //TODO fix for entities with generated id
   @Override
   public T create( T e ) throws NullArgumentEntered, IllegalArgumentException
   {
      // TODO create a separate method for order which has no duplicate id. no check needed (ask at school)
      e.validate();

      if( getRepository().existsById( e.getId() ) )
      {
         throw new IllegalArgumentException( "Entity with ID: " + e.getId() + " already exists!" );
      }

      return getRepository().save( e );
   }

   @Override
   public Optional<T> readById( ID id )
   {
      return getRepository().findById( id );
   }

   @Override
   public Iterable<T> readAll()
   {
      return getRepository().findAll();
   }

   @Override
   public void update( ID id, T e )
   {
      if( !getRepository().existsById( id ) )
      {
         throw new IllegalArgumentException( "Cannot update entity: " + e.getId() + " is not in the database!" );
      }
      if( id != e.getId() )
      {
         getRepository().deleteById( id );
      }

       getRepository().save( e );
   }

   @Override
   public void deleteById( ID id )
   {
      getRepository().deleteById( id );
   }

   protected abstract CrudRepository<T, ID> getRepository();
}
