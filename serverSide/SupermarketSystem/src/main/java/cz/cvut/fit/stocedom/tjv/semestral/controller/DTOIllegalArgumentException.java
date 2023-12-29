package cz.cvut.fit.stocedom.tjv.semestral.controller;

public class DTOIllegalArgumentException extends RuntimeException
{
   public DTOIllegalArgumentException( String message )
   {
      super( message );
   }

   @Override
   public String getMessage()
   {
      return super.getMessage();
   }

}
