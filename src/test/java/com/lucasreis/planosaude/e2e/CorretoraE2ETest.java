package com.lucasreis.planosaude.e2e;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lucasreis.planosaude.aplicacao.dto.CriarCorretoraRequest;
import com.lucasreis.planosaude.dominio.entity.TenantEntity;
import com.lucasreis.planosaude.dominio.repository.TenantRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class CorretoraE2ETest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TenantRepository tenantRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private TenantEntity tenant;

    @BeforeEach
    void setup() {
        tenant = new TenantEntity();
        tenant.setNome("Tenant E2E");
        tenant.setAtivo(true);
        tenant = tenantRepository.save(tenant);
        assertThat(tenant.getUuid()).isNotNull();
    }

    @Test
    @DisplayName("Deve criar corretora vinculada ao tenant extraído do JWT")
    void criarCorretoraComTenantDoJwt() throws Exception {
        String header = Base64.getUrlEncoder().withoutPadding().encodeToString("{\"alg\":\"none\"}".getBytes(StandardCharsets.UTF_8));
        String payload = Base64.getUrlEncoder().withoutPadding().encodeToString(("{\"tenant_uuid\":\"" + tenant.getUuid() + "\"}").getBytes(StandardCharsets.UTF_8));
        String token = header + "." + payload + ".";

        CriarCorretoraRequest request = new CriarCorretoraRequest("Corretora E2E", "12345678000190", null);

        var result = mockMvc.perform(post("/corretoras")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andReturn();

        String response = result.getResponse().getContentAsString();
        Map body = objectMapper.readValue(response, Map.class);
        Map dados = (Map) body.get("dados");

        assertThat(dados.get("tenantId")).isNotNull();
        assertThat(dados.get("tenantId").toString()).isEqualTo(tenant.getId().toString());
    }

    private String gerarTokenTenant() {
        String header = Base64.getUrlEncoder().withoutPadding().encodeToString("{\"alg\":\"none\"}".getBytes(StandardCharsets.UTF_8));
        String payload = Base64.getUrlEncoder().withoutPadding().encodeToString(("{\"tenant_uuid\":\"" + tenant.getUuid() + "\"}").getBytes(StandardCharsets.UTF_8));
        return header + "." + payload + ".";
    }

    private Map criarCorretoraViaApi(String token, String nome, String cnpj) throws Exception {
        CriarCorretoraRequest req = new CriarCorretoraRequest(nome, cnpj, null);
        var res = mockMvc.perform(post("/corretoras")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andReturn();
        return objectMapper.readValue(res.getResponse().getContentAsString(), Map.class);
    }

    @Test
    @DisplayName("Deve ler corretora por ID")
    void lerCorretoraPorId() throws Exception {
        String token = gerarTokenTenant();
        Map body = criarCorretoraViaApi(token, "Corretora Read", "11223344556677");
        Map dados = (Map) body.get("dados");
        Number id = (Number) dados.get("id");

        mockMvc.perform(get("/corretoras/" + id.longValue())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("Deve atualizar nome da corretora")
    void atualizarCorretora() throws Exception {
        String token = gerarTokenTenant();
        Map body = criarCorretoraViaApi(token, "Corretora Update", "22334455667788");
        Map dados = (Map) body.get("dados");
        Number id = (Number) dados.get("id");

        String payload = "{\"nome\":\"Corretora Atualizada\"}";
        var res = mockMvc.perform(put("/corretoras/" + id.longValue())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token)
                        .content(payload))
                .andExpect(status().isOk())
                .andReturn();

        Map bodyUpd = objectMapper.readValue(res.getResponse().getContentAsString(), Map.class);
        Map dadosUpd = (Map) bodyUpd.get("dados");
        assertThat(dadosUpd.get("nome")).isEqualTo("Corretora Atualizada");
    }

    @Test
    @DisplayName("Deve deletar corretora e retornar 404 ao buscar")
    void deletarCorretora() throws Exception {
        String token = gerarTokenTenant();
        Map body = criarCorretoraViaApi(token, "Corretora Delete", "33445566778899");
        Map dados = (Map) body.get("dados");
        Number id = (Number) dados.get("id");

        mockMvc.perform(delete("/corretoras/" + id.longValue())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        mockMvc.perform(get("/corretoras/" + id.longValue())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }
}


