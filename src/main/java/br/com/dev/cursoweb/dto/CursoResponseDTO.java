package br.com.dev.cursoweb.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CursoResponseDTO {
    private String id;
    private String name;
    private String category;
    private String professor;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}