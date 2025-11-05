package cz.cvut.fit.stocedom.supermarket.service;

import cz.cvut.fit.stocedom.supermarket.entities.OrderUP;

import java.util.Collection;

public interface OrderUPService extends CrudService<OrderUP, Long>
{
   Collection<OrderUP> readOrdersByUser( String username );
   Collection<OrderUP> readOrdersForProduct( String product );
   Collection<OrderUP> readOrdersMoreExpensiveThan( Double price );
   Collection<OrderUP> readOrdersForMoreExpensiveProductsThan( Double productPrice );
}
