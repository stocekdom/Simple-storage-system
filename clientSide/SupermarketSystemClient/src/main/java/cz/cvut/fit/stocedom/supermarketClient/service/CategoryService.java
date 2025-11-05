package cz.cvut.fit.stocedom.supermarketClient.service;

import cz.cvut.fit.stocedom.supermarketClient.api_client.CategoryClient;
import cz.cvut.fit.stocedom.supermarketClient.api_client.CrudClient;
import cz.cvut.fit.stocedom.supermarketClient.api_client.ProductClient;
import cz.cvut.fit.stocedom.supermarketClient.dto.CategoryDTO;
import cz.cvut.fit.stocedom.supermarketClient.dto.ProductDTO;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Collection;
import java.util.List;

@Service
public class CategoryService extends CrudServiceImpl<CategoryDTO, String>
{
   CategoryClient categoryClient;
   ProductClient productClient;

   private boolean isOlderThan30Days( LocalDate date1, LocalDate date2 )
   {
      long daysApart = ChronoUnit.DAYS.between( date1, date2 );
      return daysApart > 30;
   }

   public CategoryService( CategoryClient categoryClient, ProductClient productClient )
   {
      this.categoryClient = categoryClient;
      this.productClient = productClient;
   }

   public Collection<ProductDTO> showProducts( String id )
   {
      return categoryClient.showProducts( id );
   }

   public void updatePricesInCategory( String categoryId, BigDecimal percentage )
   {
      List<ProductDTO> toUpdate = categoryClient.showProducts( categoryId );

      for( ProductDTO p : toUpdate )
      {
         LocalDate now = LocalDate.now();

         if( isOlderThan30Days( p.getLastUpdate(), now ) )
         {
            p.setPricePerUnitType( p.getPricePerUnitType() * ( percentage.doubleValue() / 100 ) );
            productClient.update( p.getProductName(), p );
         }
      }
   }

   @Override
   protected CrudClient getClient()
   {
      return categoryClient;
   }
}
