package com.awa.api_callcenter.mapper;

import com.awa.api_callcenter.dto.ClientDTO;
import com.awa.api_callcenter.entity.Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Component

public class ClientMapper {
    @Autowired
    private ProblemeMapper problemeMapper;

    public ClientDTO toDTO(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setPrenom(client.getPrenom());
        dto.setTelephone(client.getTelephone());

        // PROBLÈMES + COMPTE
        if (client.getProblemes() != null) {
            var problemesDto = client.getProblemes().stream()
                    .map(problemeMapper::toDTO)
                    .collect(Collectors.toList());
            dto.setProblemes(problemesDto);
            dto.setProblemesCount(problemesDto.size()); // AJOUTE ÇA !
        } else {
            dto.setProblemes(new ArrayList<>());
            dto.setProblemesCount(0); // AJOUTE ÇA !
        }
        return dto;
    }

    public Client toEntity(ClientDTO dto) {
        Client client = new Client(dto.getNom(), dto.getPrenom(), dto.getTelephone());
        client.setId(dto.getId());
        return client;
    }
}