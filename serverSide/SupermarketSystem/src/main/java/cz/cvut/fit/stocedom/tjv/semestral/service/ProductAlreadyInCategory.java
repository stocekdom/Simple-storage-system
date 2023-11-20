package cz.cvut.fit.stocedom.tjv.semestral.service;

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
