package com.example.calculator;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class CalculatorApiIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void calculatesAndAllowsBrowserRequests() throws Exception {
        mockMvc.perform(post("/api/calculator/calculate")
                        .header("Origin", "http://localhost:3000")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"operand1\":2,\"operator\":\"+\",\"operand2\":3}"))
                .andExpect(status().isOk())
                .andExpect(header().string("Access-Control-Allow-Origin", "*"))
                .andExpect(jsonPath("$.result", is(5.0)));
    }

    @Test
    void returnsReadableClientErrorForInvalidCalculations() throws Exception {
        mockMvc.perform(post("/api/calculator/calculate")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"operand1\":5,\"operator\":\"/\",\"operand2\":0}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message", is("Cannot divide by zero")));
    }
}
