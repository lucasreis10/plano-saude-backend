package com.lucasreis.planosaude.e2e;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.lucasreis.planosaude.aplicacao.dto.CriarUsuarioRequest;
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

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("dev")
class UsuarioE2ETest {

    @Autowired
    private MockMvc mockMvc;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private TenantRepository tenantRepository;

    private TenantEntity tenant;

    @BeforeEach
    void setup() {
        tenant = new TenantEntity();
        tenant.setNome("Tenant User E2E");
        tenant.setAtivo(true);
        tenant = tenantRepository.save(tenant);
        assertThat(tenant.getUuid()).isNotNull();
    }

    private String gerarTokenTenant() {
        String header = Base64.getUrlEncoder().withoutPadding().encodeToString("{\"alg\":\"none\"}".getBytes(StandardCharsets.UTF_8));
        String payload = Base64.getUrlEncoder().withoutPadding().encodeToString(("{\"tenant_uuid\":\"" + tenant.getUuid() + "\"}").getBytes(StandardCharsets.UTF_8));
        return header + "." + payload + ".";
    }

    @Test
    @DisplayName("E2E - criar, ler, atualizar e deletar usuário (4 fases)")
    void fluxoUsuarioCrud() throws Exception {
        // setup
        String token = gerarTokenTenant();
        CriarUsuarioRequest req = new CriarUsuarioRequest("user@e2e.com", "senha123", "User E2E");

        // execute (criar)
        var resCriar = mockMvc.perform(post("/usuarios")
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andReturn();

        Map bodyCriar = objectMapper.readValue(resCriar.getResponse().getContentAsString(), Map.class);
        Map dados = (Map) bodyCriar.get("dados");
        Number id = (Number) dados.get("id");

        // execute (ler)
        mockMvc.perform(get("/usuarios/" + id.longValue())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());

        // execute (atualizar)
        String atualizacao = "{\"nome\":\"User E2E Atualizado\"}";
        var resAtualizar = mockMvc.perform(put("/usuarios/" + id.longValue())
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("Authorization", "Bearer " + token)
                        .content(atualizacao))
                .andExpect(status().isOk())
                .andReturn();
        Map bodyUpd = objectMapper.readValue(resAtualizar.getResponse().getContentAsString(), Map.class);
        Map dadosUpd = (Map) bodyUpd.get("dados");
        assertThat(dadosUpd.get("nome")).isEqualTo("User E2E Atualizado");

        // execute (deletar) + verify
        mockMvc.perform(delete("/usuarios/" + id.longValue())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk());
        mockMvc.perform(get("/usuarios/" + id.longValue())
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isNotFound());
    }
}


