package com.awa.api_callcenter.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProblemeDTO {
    private Long id;
    private String description;
    private String statut;
    private Long clientId;

}


