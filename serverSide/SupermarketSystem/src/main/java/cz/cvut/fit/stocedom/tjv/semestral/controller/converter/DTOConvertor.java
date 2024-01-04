package cz.cvut.fit.stocedom.tjv.semestral.controller.converter;

public interface DTOConvertor<DTO, Entity>
{
   DTO toDTO( Entity entity );

   Entity toEntity( DTO dto );
}
