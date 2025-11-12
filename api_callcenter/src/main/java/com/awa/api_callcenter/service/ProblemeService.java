package com.awa.api_callcenter.service;

import com.awa.api_callcenter.dto.ProblemeDTO;
import com.awa.api_callcenter.entity.Client;
import com.awa.api_callcenter.entity.Probleme;

import com.awa.api_callcenter.mapper.ProblemeMapper;
import com.awa.api_callcenter.repository.ClientRepository;
import com.awa.api_callcenter.repository.ProblemeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProblemeService {


    @Autowired private ProblemeRepository problemeRepository;
    @Autowired private ClientRepository clientRepository;
    @Autowired private ProblemeMapper problemeMapper;

    public ProblemeDTO save(ProblemeDTO problemeDTO) {
        Client client = clientRepository.findById(problemeDTO.getClientId())
                .orElseThrow(() -> new RuntimeException("Client not found"));
        Probleme probleme = problemeMapper.toEntity(problemeDTO, client);
        probleme = problemeRepository.save(probleme);
        return problemeMapper.toDTO(probleme);
    }
   /* public ProblemeDTO save(ProblemeDTO dto) {
        Probleme entity = problemeMapper.toEntity(dto);
        entity = problemeRepository.save(entity);
        return problemeMapper.toDTO(entity);
    }*/

    /*public ProblemeDTO findById(Long id) {
        Probleme probleme = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Probleme not found"));
        return problemeMapper.toDTO(probleme);
    }*/


    public ProblemeDTO findById(Long id) {
        return problemeRepository.findById(id)
                .map(problemeMapper::toDTO)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }


    public List<ProblemeDTO> findAll() {
        return problemeRepository.findAll().stream()
                .map(problemeMapper::toDTO)
                .collect(Collectors.toList());
    }


    public ProblemeDTO updateProbleme(Long id, ProblemeDTO dto) {
        Probleme entity = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));
        entity.setDescription(dto.getDescription());
        entity.setStatut(dto.getStatut());
        entity = problemeRepository.save(entity);
        return problemeMapper.toDTO(entity);
    }


   /* public ProblemeDTO updateProbleme(Long id, ProblemeDTO problemeDTO) {
        Probleme existingProbleme = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Probleme not found"));
        existingProbleme.setDescription(problemeDTO.getDescription());
        existingProbleme.setStatut(problemeDTO.getStatut());
        Probleme updatedProbleme = problemeRepository.save(existingProbleme);
        return problemeMapper.toDTO(updatedProbleme);
    }*/

    /*public void deleteProbleme(Long id) {
        Probleme probleme = problemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Probleme not found"));
        problemeRepository.delete(probleme);
    }*/

    public void deleteProbleme(Long id) {
        problemeRepository.deleteById(id);
    }


}
