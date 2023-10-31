package cz.cvut.fit.stocedom.tjv.semestral.repository;

import java.util.Optional;

public interface CrudRepository<T, ID>
{
   T save( T e );

   boolean existsById( ID id );

   Optional<T> findById( ID id );

   Iterable<T> findAll();

   void deleteById( ID id );
}
