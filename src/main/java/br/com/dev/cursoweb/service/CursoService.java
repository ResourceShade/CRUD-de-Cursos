package br.com.dev.cursoweb.service;

import br.com.dev.cursoweb.client.CursoClient;
import br.com.dev.cursoweb.dto.CursoRequestDTO;
import br.com.dev.cursoweb.dto.CursoResponseDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoClient cursoClient;

    public CursoService(CursoClient cursoClient) {
        this.cursoClient = cursoClient;
    }

    public List<CursoResponseDTO> listarCursos() {
        return cursoClient.findAll();
    }

    public CursoResponseDTO buscarPorId(String id) {
        return cursoClient.findById(id);
    }

    public void criarCurso(CursoRequestDTO dto) {
        cursoClient.create(dto);
    }

    public void deletarCurso(String id) {
        cursoClient.delete(id);
    }

    public void alterarStatus(String id) {
        cursoClient.toggleStatus(id);
    }
}