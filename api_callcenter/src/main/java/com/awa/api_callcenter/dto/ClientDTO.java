package com.awa.api_callcenter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@NoArgsConstructor
public class ClientDTO {
    private Long id;
    private String nom;
    private String prenom;
    private String telephone;
    private int problemesCount;
    private List<ProblemeDTO> problemes;

    public int getProblemesCount() { return problemesCount; }
    public void setProblemesCount(int problemesCount) {
        this.problemesCount = problemesCount;
    }
}