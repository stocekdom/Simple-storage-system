package cz.cvut.fit.stocedom.tjv.semestral.service;

public class NullArgumentEntered extends RuntimeException
{
   public NullArgumentEntered( String message )
   {
      super( message );
   }

   @Override
   public String getMessage()
   {
      return super.getMessage();
   }
}
