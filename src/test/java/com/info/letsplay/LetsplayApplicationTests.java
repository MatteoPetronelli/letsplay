package com.info.letsplay;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.info.letsplay.models.User;

@SpringBootTest
@AutoConfigureMockMvc
class LetsplayApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Test
    void contextLoads() {
    }

    @Test
    void getProductsShouldReturnOk() throws Exception {
        mockMvc.perform(get("/products"))
               .andExpect(status().isOk());
    }

    @Test
    void createProductWithoutTokenShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(post("/products")
               .contentType(MediaType.APPLICATION_JSON)
               .content("{\"name\":\"Clavier\",\"description\":\"Mecanique\",\"price\":50.0}"))
               .andExpect(status().isUnauthorized());
    }

    @Test
    void accessUsersWithoutTokenShouldReturnUnauthorized() throws Exception {
        mockMvc.perform(get("/users"))
               .andExpect(status().isUnauthorized());
    }

    @Test
    void registerWithInvalidDataShouldReturnBadRequest() throws Exception {
        User invalidUser = new User("", "emailinvalide", "123", "USER");
        
        mockMvc.perform(post("/auth/register")
               .contentType(MediaType.APPLICATION_JSON)
               .content(objectMapper.writeValueAsString(invalidUser)))
               .andExpect(status().isBadRequest());
    }

    @Test
    void registerWithoutBodyShouldReturnBadRequest() throws Exception {
        mockMvc.perform(post("/auth/register")
               .contentType(MediaType.APPLICATION_JSON))
               .andExpect(status().isBadRequest());
    }
}