package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;

import java.util.ArrayList;

public interface OrderUPRepository extends CrudRepository<OrderUP, Long>
{
   ArrayList<OrderUP> findOrdersByUser( String username );
}
