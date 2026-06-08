package com.fintech.cuenta_service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fintech.cuenta_service.domain.model.TipoCuenta;
import com.fintech.cuenta_service.infrastructure.persistence.entity.ClienteSnapshotEntity;
import com.fintech.cuenta_service.infrastructure.persistence.entity.CuentaEntity;
import com.fintech.cuenta_service.infrastructure.persistence.repository.SpringDataClienteSnapshotRepository;
import com.fintech.cuenta_service.infrastructure.persistence.repository.SpringDataCuentaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Map;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CuentaServiceApplicationTests {
    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private SpringDataClienteSnapshotRepository clienteRepository;
    @Autowired private SpringDataCuentaRepository cuentaRepository;

    @BeforeEach
    void setUp() {
        cuentaRepository.deleteAll();
        clienteRepository.deleteAll();
        clienteRepository.save(ClienteSnapshotEntity.builder().clienteId(1L).nombre("Jose Lema").identificacion("123").estado(true).build());
        cuentaRepository.save(CuentaEntity.builder().numeroCuenta("478758").tipoCuenta(TipoCuenta.AHORROS).saldoInicial(new BigDecimal("2000.00")).saldoActual(new BigDecimal("2000.00")).estado(true).clienteId(1L).build());
    }

    @Test
    void shouldRejectMovementWhenBalanceIsInsufficient() throws Exception {
        String payload = objectMapper.writeValueAsString(Map.of("cuentaId", cuentaRepository.findAll().get(0).getCuentaId(), "fecha", "2022-02-10", "valor", new BigDecimal("-2500.00")));
        mockMvc.perform(post("/movimientos").contentType(MediaType.APPLICATION_JSON).content(payload))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Saldo no disponible"));
    }
}
