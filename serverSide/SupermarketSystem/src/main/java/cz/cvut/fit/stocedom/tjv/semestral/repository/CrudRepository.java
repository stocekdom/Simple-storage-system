package cz.cvut.fit.stocedom.tjv.semestral.repository;

public interface CrudRepository<T, ID>
{
   T save( T e );

   boolean existsById( ID id );

   Iterable<T> findAll();

   void deleteById( ID id );
}
