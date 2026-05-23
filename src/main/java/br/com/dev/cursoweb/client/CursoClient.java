package br.com.dev.cursoweb.client;

import br.com.dev.cursoweb.dto.CursoRequestDTO;
import br.com.dev.cursoweb.dto.CursoResponseDTO;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Component
public class CursoClient {

    private final RestTemplate restTemplate;

    private final String BASE_URL = "http://localhost:8080/cursos";

    public CursoClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<CursoResponseDTO> findAll() {
        CursoResponseDTO[] response =
                restTemplate.getForObject(BASE_URL, CursoResponseDTO[].class);

        return response != null ? List.of(response) : List.of();
    }

    public CursoResponseDTO findById(String id) {
        return restTemplate.getForObject(BASE_URL + "/" + id, CursoResponseDTO.class);
    }

    public void create(CursoRequestDTO dto) {
        restTemplate.postForObject(BASE_URL, dto, Void.class);
    }

    public void delete(String id) {
        restTemplate.delete(BASE_URL + "/" + id);
    }

    public void toggleStatus(String id) {
        restTemplate.exchange(
            BASE_URL + "/" + id + "/active",
            org.springframework.http.HttpMethod.PATCH,
            null,
            Void.class
        );
    }
}