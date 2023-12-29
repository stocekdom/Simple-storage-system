package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.OrderUP;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Collection;

@Repository
public interface OrderUPRepository extends JpaRepository<OrderUP, Long>
{
   Collection<OrderUP> findByOrderedByUserUsername( String username );
   Collection<OrderUP> findByOrderedProductProductName( String product );

   @Query( "SELECT o FROM OrderUP o JOIN o.orderedProduct p WHERE o.amount * p.pricePerUnitType > :price" )
   Collection<OrderUP> findOrderUPByPriceHigherThan( Double price );
}
