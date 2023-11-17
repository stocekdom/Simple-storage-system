package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface OrderUPRepository extends CrudRepository<OrderUP, Long>
{
   Collection<OrderUP> findByOrderedByUserUsername( String username );
   //Collection<OrderUP> findOrdersByOrderedByUser_Username( String username );
}
