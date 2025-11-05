package cz.cvut.fit.stocedom.supermarket.service;

public class ProductNotInCategory extends RuntimeException
{
   public ProductNotInCategory( String message )
   {
      super( message );
   }

   @Override
   public String getMessage()
   {
      return super.getMessage();
   }
}
