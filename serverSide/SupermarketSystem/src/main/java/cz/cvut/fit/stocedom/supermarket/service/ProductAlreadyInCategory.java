package cz.cvut.fit.stocedom.supermarket.service;

public class ProductAlreadyInCategory extends RuntimeException
{
   public ProductAlreadyInCategory( String message )
   {
      super( message );
   }

   @Override
   public String getMessage()
   {
      return super.getMessage();
   }
}
