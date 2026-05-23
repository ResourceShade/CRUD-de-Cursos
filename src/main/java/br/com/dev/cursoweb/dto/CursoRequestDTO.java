package br.com.dev.cursoweb.dto;

import lombok.Data;

@Data
public class CursoRequestDTO {
    private String name;
    private String category;
    private String professor;
}