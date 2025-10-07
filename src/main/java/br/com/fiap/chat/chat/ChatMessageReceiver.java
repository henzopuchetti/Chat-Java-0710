package br.com.fiap.chat.chat;

import br.com.fiap.chat.config.RabbitMQConfig;
import lombok.Getter;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Getter
public class ChatMessageReceiver {

    private final List<String> messages = new ArrayList<>();
    private final SimpMessagingTemplate messagingTemplate;

    public ChatMessageReceiver(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    // Recebe mensagens da fila e armazena na lista
    @RabbitListener(queues = RabbitMQConfig.CHAT_QUEUE)
    public void receive(String message) {
        messages.add(message);
        // também repassa em tempo real para quem está conectado no WebSocket
        messagingTemplate.convertAndSend("/topic/messages", message);
    }
}
