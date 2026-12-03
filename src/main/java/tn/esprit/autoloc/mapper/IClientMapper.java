package tn.esprit.autoloc.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.autoloc.DTO.ClientDto;
import tn.esprit.autoloc.domain.Client;

@Mapper(componentModel = "spring")
public interface IClientMapper {

    @Mapping(target = "name", source = "nom")
    ClientDto convertToDto(Client client);

    @Mapping(target = "nom", source = "name")
    Client convertToEntity(ClientDto clientDto);
}