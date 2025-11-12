package com.awa.api_callcenter.service;

import com.awa.api_callcenter.dto.ClientDTO;
import com.awa.api_callcenter.dto.ProblemeDTO;
import com.awa.api_callcenter.entity.Client;
import com.awa.api_callcenter.entity.Probleme;
import com.awa.api_callcenter.mapper.ClientMapper;
import com.awa.api_callcenter.mapper.ProblemeMapper;
import com.awa.api_callcenter.repository.ClientRepository;

import com.awa.api_callcenter.repository.ProblemeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private ProblemeRepository problemeRepository;
    @Autowired
    private ClientMapper clientMapper;
    @Autowired
    private ProblemeMapper problemeMapper;

    public ClientDTO save(ClientDTO clientDTO) {
        Client client = clientMapper.toEntity(clientDTO);
        client = clientRepository.save(client);
        return clientMapper.toDTO(client);
    }

    public ClientDTO findById(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        return clientMapper.toDTO(client);
    }

    public List<ClientDTO> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ClientDTO updateClient(Long id, ClientDTO clientDTO) {
        Client existingClient = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        existingClient.setNom(clientDTO.getNom());
        existingClient.setPrenom(clientDTO.getPrenom());
        existingClient.setTelephone(clientDTO.getTelephone());
        Client updatedClient = clientRepository.save(existingClient);
        return clientMapper.toDTO(updatedClient);
    }

    public void deleteClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        clientRepository.delete(client);
    }

    public List<ProblemeDTO> findProblemesByClientId(Long clientId) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));
        return client.getProblemes().stream()
                .map(problemeMapper::toDTO)
                .collect(Collectors.toList());
    }

    public List<ClientDTO> searchClients(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return findAll();
        }
        return clientRepository.searchByKeyword(keyword).stream()
                .map(clientMapper::toDTO)
                .collect(Collectors.toList());
    }

    public ProblemeDTO updateProbleme(Long clientId, Long problemeId, ProblemeDTO dto) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Probleme probleme = client.getProblemes().stream()
                .filter(p -> p.getId().equals(problemeId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Probleme not found"));

        probleme.setDescription(dto.getDescription());
        probleme.setStatut(dto.getStatut());

        clientRepository.save(client); // Cascade = ALL → sauvegarde le problème
        return problemeMapper.toDTO(probleme);
    }

    public ProblemeDTO createProbleme(Long clientId, ProblemeDTO dto) {
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new RuntimeException("Client not found"));

        Probleme probleme = problemeMapper.toEntity(dto, client);
        probleme = problemeRepository.save(probleme);

        return problemeMapper.toDTO(probleme);
    }
}