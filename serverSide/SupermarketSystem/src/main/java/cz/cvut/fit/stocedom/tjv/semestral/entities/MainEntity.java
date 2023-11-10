package cz.cvut.fit.stocedom.tjv.semestral.entities;

public interface MainEntity<ID>
{
   ID getId();

   void validate();
}
