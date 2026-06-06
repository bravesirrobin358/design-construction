package seg3102.rabbit_chat

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class RabbitChatApplication

fun main(args: Array<String>) {
	runApplication<RabbitChatApplication>(*args)
}
