package com.example.tarefas.service;

import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public List<Tarefa> listarTodas() {
        return tarefaRepository.findAll();
    }

    public Tarefa buscarPorId(Long id) {
        return tarefaRepository.findById(id)
                .orElseThrow(() -> new TarefaNaoEncontradaException("Tarefa não encontrada com id: " + id));
    }

    @Transactional
    public Tarefa criar(TarefaRequestDTO dto) {
        Tarefa tarefa = Tarefa.builder()
                .titulo(dto.getTitulo())
                .descricao(dto.getDescricao())
                .dataVencimento(dto.getDataVencimento())
                .status(StatusTarefa.PENDENTE)
                .build();

        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public Tarefa atualizar(Long id, TarefaRequestDTO dto) {
        Tarefa tarefa = buscarPorId(id);

        tarefa.setTitulo(dto.getTitulo());
        tarefa.setDescricao(dto.getDescricao());
        tarefa.setDataVencimento(dto.getDataVencimento());

        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public void deletar(Long id) {
        Tarefa tarefa = buscarPorId(id);
        tarefaRepository.delete(tarefa);
    }

    @Transactional
    public Tarefa concluir(Long id) {
        Tarefa tarefa = buscarPorId(id);

        tarefa.setStatus(StatusTarefa.CONCLUIDA);
        tarefa.setDataConclusao(LocalDateTime.now());

        return tarefaRepository.save(tarefa);
    }

    @Transactional
    public Tarefa reabrir(Long id) {
        Tarefa tarefa = buscarPorId(id);

        if (tarefa.getStatus() == StatusTarefa.PENDENTE) {
            throw new OperacaoInvalidaException(
                "Não é possível reabrir uma tarefa com status PENDENTE"
            );
        }

        tarefa.setStatus(StatusTarefa.REABERTA);
        tarefa.setDataConclusao(null);

        return tarefaRepository.save(tarefa);
    }
}
