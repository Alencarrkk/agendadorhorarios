package com.aleproject.agendador_horarios.services;

import com.aleproject.agendador_horarios.infrastructure.entity.AgendamentoEntity;
import com.aleproject.agendador_horarios.infrastructure.repository.AgendamentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor

public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public AgendamentoEntity salvarAgendamento(AgendamentoEntity agendamentoEntity) {
        LocalDateTime horaAgendamento = agendamentoEntity.getDataHoraAgendamento();
        LocalDateTime horaFim = agendamentoEntity.getDataHoraAgendamento().plusHours(1);
        AgendamentoEntity agendados = agendamentoRepository
                .findByServicoAndDataHoraAgendamentoBetween(agendamentoEntity.getServico(), horaAgendamento, horaFim);
        if (Objects.nonNull(agendados)) {
            throw new RuntimeException("Horário já está preenchido");
        }
        return agendamentoRepository.save(agendamentoEntity);
    }

    public void deletarAgendameto(LocalDateTime dataHoraAgendamento, String Cliente) {
        agendamentoRepository.deleteByDataHoraAgendamentoAndCliente(dataHoraAgendamento, Cliente);
    }

    public List<AgendamentoEntity> buscarAgendamentosDia(LocalDate data){
        LocalDateTime primeiraHoraDia = data.atStartOfDay();
        LocalDateTime horaFinalDia = data.atTime(23, 59, 59);
        return agendamentoRepository.findByDataHoraAgendamentoBetween(primeiraHoraDia, horaFinalDia);
    }

    public AgendamentoEntity alterarAgendamento(AgendamentoEntity agendamentoEntity, String cliente,  LocalDateTime dataHoraAgendamento) {
        AgendamentoEntity agenda = agendamentoRepository.findByDataHoraAgendamentoAndCliente(dataHoraAgendamento, cliente);
        if (Objects.isNull(agenda)) {
            throw new RuntimeException("Horário não está preenchido");
        }
        agendamentoEntity.setId(agenda.getId());
        return agendamentoRepository.save(agendamentoEntity);
    }
}
