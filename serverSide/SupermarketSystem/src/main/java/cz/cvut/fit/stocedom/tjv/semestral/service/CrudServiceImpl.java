package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.MainEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public abstract class CrudServiceImpl<T extends MainEntity<ID>, ID> implements CrudService<T, ID>
{
   @Override
   public T create( T e ) throws NullArgumentEntered, IllegalArgumentException
   {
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
      if( id == null )
      {
         return Optional.empty();
      }

      return getRepository().findById( id );
   }

   @Override
   public List<T> readAll()
   {
      return getRepository().findAll();
   }

   @Override
   public void update( ID id, T e ) throws IllegalArgumentException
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

   protected abstract JpaRepository<T, ID> getRepository();
}
