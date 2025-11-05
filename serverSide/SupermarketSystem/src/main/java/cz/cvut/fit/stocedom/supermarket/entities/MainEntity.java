package cz.cvut.fit.stocedom.supermarket.entities;

public interface MainEntity<ID>
{
   ID getId();

   void validate();
}
