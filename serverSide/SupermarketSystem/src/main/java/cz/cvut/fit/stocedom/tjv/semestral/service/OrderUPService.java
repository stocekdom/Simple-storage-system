package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;

import java.util.Collection;

public interface OrderUPService extends CrudService<OrderUP, Long>
{
   Collection<OrderUP> readOrdersByUser( String username );
   Collection<OrderUP> readOrdersForProduct( String product );
   Collection<OrderUP> readOrdersMoreExpensiveThan( Double price );
   Collection<OrderUP> readOrdersForMoreExpensiveProductsThan( Double productPrice );
}
