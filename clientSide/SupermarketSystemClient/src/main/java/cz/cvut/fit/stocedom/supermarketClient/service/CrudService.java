package cz.cvut.fit.stocedom.supermarketClient.service;

import java.util.Collection;
import java.util.Optional;

public interface CrudService<T, ID>
{
   Collection<T> readAll();

   Optional<T> readById( ID id);

   void create(T data);

   void update(ID id, T data);

   void delete(ID id);
}
