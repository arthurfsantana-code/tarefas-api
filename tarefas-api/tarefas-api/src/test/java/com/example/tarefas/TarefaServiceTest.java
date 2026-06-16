package com.example.tarefas;

import com.example.tarefas.model.StatusTarefa;
import com.example.tarefas.model.Tarefa;
import com.example.tarefas.repository.TarefaRepository;
import com.example.tarefas.service.OperacaoInvalidaException;
import com.example.tarefas.service.TarefaNaoEncontradaException;
import com.example.tarefas.service.TarefaRequestDTO;
import com.example.tarefas.service.TarefaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TarefaServiceTest {

    @Mock
    private TarefaRepository tarefaRepository;

    @InjectMocks
    private TarefaService tarefaService;

    private Tarefa tarefaPendente;
    private Tarefa tarefaConcluida;

    @BeforeEach
    void setUp() {
        tarefaPendente = Tarefa.builder()
                .id(1L)
                .titulo("Estudar Spring Boot")
                .descricao("Estudar conceitos básicos")
                .status(StatusTarefa.PENDENTE)
                .build();

        tarefaConcluida = Tarefa.builder()
                .id(2L)
                .titulo("Ler documentação")
                .status(StatusTarefa.CONCLUIDA)
                .build();
    }

    @Test
    @DisplayName("Deve criar tarefa com status PENDENTE")
    void deveCriarTarefaComStatusPendente() {
        TarefaRequestDTO dto = new TarefaRequestDTO();
        dto.setTitulo("Nova tarefa");

        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(i -> i.getArgument(0));

        Tarefa criada = tarefaService.criar(dto);

        assertThat(criada.getStatus()).isEqualTo(StatusTarefa.PENDENTE);
        assertThat(criada.getTitulo()).isEqualTo("Nova tarefa");
        verify(tarefaRepository).save(any(Tarefa.class));
    }

    @Test
    @DisplayName("Deve concluir tarefa e preencher dataConclusao")
    void deveConcluirTarefa() {
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefaPendente));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(i -> i.getArgument(0));

        Tarefa concluida = tarefaService.concluir(1L);

        assertThat(concluida.getStatus()).isEqualTo(StatusTarefa.CONCLUIDA);
        assertThat(concluida.getDataConclusao()).isNotNull();
    }

    @Test
    @DisplayName("Deve reabrir tarefa CONCLUIDA")
    void deveReabrirTarefaConcluida() {
        when(tarefaRepository.findById(2L)).thenReturn(Optional.of(tarefaConcluida));
        when(tarefaRepository.save(any(Tarefa.class))).thenAnswer(i -> i.getArgument(0));

        Tarefa reaberta = tarefaService.reabrir(2L);

        assertThat(reaberta.getStatus()).isEqualTo(StatusTarefa.REABERTA);
        assertThat(reaberta.getDataConclusao()).isNull();
    }

    @Test
    @DisplayName("Não deve reabrir tarefa PENDENTE")
    void naoDeveReabrirTarefaPendente() {
        when(tarefaRepository.findById(1L)).thenReturn(Optional.of(tarefaPendente));

        assertThatThrownBy(() -> tarefaService.reabrir(1L))
                .isInstanceOf(OperacaoInvalidaException.class)
                .hasMessageContaining("PENDENTE");
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar tarefa inexistente")
    void deveLancarExcecaoTarefaNaoEncontrada() {
        when(tarefaRepository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> tarefaService.buscarPorId(99L))
                .isInstanceOf(TarefaNaoEncontradaException.class);
    }
}
