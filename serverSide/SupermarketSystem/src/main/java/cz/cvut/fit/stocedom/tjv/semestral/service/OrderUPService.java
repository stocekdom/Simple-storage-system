package cz.cvut.fit.stocedom.tjv.semestral.service;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;

import java.util.ArrayList;

public interface OrderUPService extends CrudService<OrderUP, Long>
{
   ArrayList<OrderUP> ordersByUser( String username );
}
