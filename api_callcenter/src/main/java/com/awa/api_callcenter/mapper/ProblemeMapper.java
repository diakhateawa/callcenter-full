package com.awa.api_callcenter.mapper;

import com.awa.api_callcenter.dto.ProblemeDTO;
import com.awa.api_callcenter.entity.Client;
import com.awa.api_callcenter.entity.Probleme;
import org.springframework.stereotype.Component;

@Component
public class ProblemeMapper {


    public ProblemeDTO toDTO(Probleme probleme) {
        ProblemeDTO dto = new ProblemeDTO();
        dto.setId(probleme.getId());
        dto.setDescription(probleme.getDescription());
        dto.setStatut(probleme.getStatut());
        dto.setClientId(probleme.getClient() != null ? probleme.getClient().getId() : null);
        return dto;
    }

    public Probleme toEntity(ProblemeDTO dto, Client client) {
        Probleme probleme = new Probleme();
        probleme.setId(dto.getId());
        probleme.setDescription(dto.getDescription());
        probleme.setStatut(dto.getStatut());
        probleme.setClient(client);
        return probleme;
    }
}