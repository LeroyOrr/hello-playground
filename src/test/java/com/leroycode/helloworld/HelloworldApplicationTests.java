package com.leroycode.helloworld;

import com.leroycode.helloworld.Controller.HelloWorldController;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@Slf4j
@SpringBootTest
@AutoConfigureMockMvc
class HelloworldApplicationTests {
    HelloWorldController myHelloWorldController = new HelloWorldController();
    HelloWorldController mockHelloWorldController = mock(HelloWorldController.class);

    @Autowired
    private MockMvc mockMvc;

    @Test
    void validateHelloWorld() {
        assertEquals("Hello World!", this.myHelloWorldController.hello());
    }

    @Test
    void notNull() {
        assertNotNull(this.myHelloWorldController.hello());
    }

    @Test
    void helloWorldNotFound() {
        when(mockHelloWorldController.hello()).thenReturn(null);
        assertNull(mockHelloWorldController.hello());
    }

    @Test
    void testEndpointReturnsOk() throws Exception {
        mockMvc.perform(get("/hello")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());
    }

}
