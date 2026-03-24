package me.spark.springDeveloper;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TestController1Test {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void getTestAPI() throws Exception {
        mockMvc.perform(get("/test2"))
                .andExpect(status().isCreated())
                .andExpect(content().string("Hello World"))
                .andDo(print());

    }
}