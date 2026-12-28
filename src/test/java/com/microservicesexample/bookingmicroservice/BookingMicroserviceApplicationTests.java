package com.microservicesexample.bookingmicroservice;

import com.microservicesexample.bookingmicroservice.client.StockClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureMockMvc
class BookingMicroserviceApplicationTests {

    @Autowired
    private MockMvc mvc;
    @MockBean
    private StockClient stockClient;

    private int reservar(String code) throws Exception {
        return mvc.perform(post("/api/booking").with(jwt()).contentType(MediaType.APPLICATION_JSON)
                .content("{\"code\":\"" + code + "\",\"quantity\":2}")).andReturn().getResponse().getStatus();
    }

    @Test
    void reservaSoloSiHayStock() throws Exception {
        when(stockClient.isAvailable(eq("A1"), eq(2), anyString())).thenReturn(true);

        mvc.perform(get("/api/booking")).andExpect(status().isUnauthorized());
        org.junit.jupiter.api.Assertions.assertEquals(201, reservar("A1"));
        org.junit.jupiter.api.Assertions.assertEquals(409, reservar("B2"));
        org.junit.jupiter.api.Assertions.assertEquals(400, reservar(""));
        mvc.perform(get("/api/booking").with(jwt())).andExpect(jsonPath("$.length()").value(1));
    }
}
