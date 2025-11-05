package cz.cvut.fit.stocedom.supermarket.service;

import java.util.List;
import java.util.Optional;

public interface CrudService<T, ID>
{
   T create( T e );

   Optional<T> readById( ID id );

   List<T> readAll();

   void update( ID id, T e );

   void deleteById( ID id );
}