package cz.cvut.fit.stocedom.supermarket.controller.converter;

public interface DTOConvertor<DTO, Entity>
{
   DTO toDTO( Entity entity );

   Entity toEntity( DTO dto );
}
