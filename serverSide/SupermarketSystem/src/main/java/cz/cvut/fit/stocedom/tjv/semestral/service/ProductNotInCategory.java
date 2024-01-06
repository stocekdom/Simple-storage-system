package cz.cvut.fit.stocedom.tjv.semestral.service;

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
