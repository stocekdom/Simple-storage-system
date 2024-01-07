package cz.cvut.fit.stocedom.semestral.client.service;

import cz.cvut.fit.stocedom.semestral.client.api_client.CrudClient;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public abstract class CrudServiceImpl<T, ID> implements CrudService<T, ID>
{
   @Override
   public List<T> readAll()
   {
      return getClient().readAll();
   }

   @Override
   public Optional<T> readById( ID id )
   {
      return getClient().findById( id );
   }

   @Override
   public void create( T data )
   {
      getClient().create( data );
   }

   @Override
   public void update( ID id, T data )
   {
      getClient().update( id, data );
   }

   @Override
   public void delete( ID id )
   {
      getClient().delete( id );
   }

   protected abstract CrudClient getClient();
}
