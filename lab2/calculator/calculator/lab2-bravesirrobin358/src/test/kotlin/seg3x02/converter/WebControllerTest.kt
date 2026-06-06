package seg3x02.converter

import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders
import org.springframework.test.web.servlet.result.MockMvcResultMatchers

@WebMvcTest
class WebControllerTest {
    @Autowired
    lateinit var mockMvc: MockMvc

    @Test
    fun request_to_home() {
        mockMvc.perform(MockMvcRequestBuilders.get("/"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.view().name("home"))
    }

    @Test
    fun addition() {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/calculator")
                .param("number1", "7")
                .param("number2", "5")
                .param("operation", "add"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.model().attribute("result", 12))
            .andExpect(MockMvcResultMatchers.view().name("home"))
    }

    @Test
    fun addition_decimals() {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/calculator")
                .param("number1", "7")
                .param("number2", "5.5")
                .param("operation", "add"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.model().attribute("result", 12.5))
            .andExpect(MockMvcResultMatchers.view().name("home"))
    }

    @Test
    fun subtraction() {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/calculator")
                .param("number1", "7")
                .param("number2", "5")
                .param("operation", "sub"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.model().attribute("result", 2))
            .andExpect(MockMvcResultMatchers.view().name("home"))
    }

    @Test
    fun multiplication() {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/calculator")
                .param("number1", "7")
                .param("number2", "5")
                .param("operation", "mul"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.model().attribute("result", 35))
            .andExpect(MockMvcResultMatchers.view().name("home"))
    }

    @Test
    fun division() {
        mockMvc.perform(
            MockMvcRequestBuilders.get("/calculator")
                .param("number1", "44")
                .param("number2", "11")
                .param("operation", "divi"))
            .andExpect(MockMvcResultMatchers.status().isOk)
            .andExpect(MockMvcResultMatchers.model().attribute("result", 4))
            .andExpect(MockMvcResultMatchers.view().name("home"))
    }

}
