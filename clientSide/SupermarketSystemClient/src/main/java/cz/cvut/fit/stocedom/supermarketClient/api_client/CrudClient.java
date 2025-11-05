package cz.cvut.fit.stocedom.supermarketClient.api_client;

import java.util.List;
import java.util.Optional;

public interface CrudClient<T, ID>
{
   List<T> readAll();

   Optional<T> findById( ID id);

   void create(T data);

   void update(ID id, T data);

   void delete(ID id);

}
