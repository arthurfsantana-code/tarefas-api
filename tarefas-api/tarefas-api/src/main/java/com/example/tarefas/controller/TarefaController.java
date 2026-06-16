package com.example.tarefas.controller;

import com.example.tarefas.model.Tarefa;
import com.example.tarefas.service.TarefaRequestDTO;
import com.example.tarefas.service.TarefaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
@RequiredArgsConstructor
public class TarefaController {

    private final TarefaService tarefaService;

    // POST /api/tarefas → Criar tarefa
    @PostMapping
    public ResponseEntity<Tarefa> criar(@RequestBody @Valid TarefaRequestDTO dto) {
        Tarefa tarefa = tarefaService.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(tarefa);
    }

    // GET /api/tarefas → Listar todas
    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTodas() {
        return ResponseEntity.ok(tarefaService.listarTodas());
    }

    // GET /api/tarefas/{id} → Obter por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.buscarPorId(id));
    }

    // PUT /api/tarefas/{id} → Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(
            @PathVariable Long id,
            @RequestBody @Valid TarefaRequestDTO dto) {
        return ResponseEntity.ok(tarefaService.atualizar(id, dto));
    }

    // DELETE /api/tarefas/{id} → Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        tarefaService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // PATCH /api/tarefas/{id}/concluir → Concluir tarefa
    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Tarefa> concluir(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.concluir(id));
    }

    // PATCH /api/tarefas/{id}/reabrir → Reabrir tarefa
    @PatchMapping("/{id}/reabrir")
    public ResponseEntity<Tarefa> reabrir(@PathVariable Long id) {
        return ResponseEntity.ok(tarefaService.reabrir(id));
    }
}
