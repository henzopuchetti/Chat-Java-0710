package br.com.fiap.chat.chat;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ChatController {

    private final ChatMessageSender chatMessageSender;
    private final ChatMessageReceiver chatMessageReceiver;

    public ChatController(ChatMessageSender chatMessageSender,
                          ChatMessageReceiver chatMessageReceiver) {
        this.chatMessageSender = chatMessageSender;
        this.chatMessageReceiver = chatMessageReceiver;
    }

    // Página principal: carrega as mensagens da lista do receiver e envia para a view
    @GetMapping({"/", "/chat"})
    public String chat(Model model) {
        model.addAttribute("messages", chatMessageReceiver.getMessages());
        return "chat"; // renderiza templates/chat.html
    }

    // Envia mensagem -> vai para a fila do RabbitMQ -> receiver consome e atualiza a tela via WS
    @PostMapping("/send")
    public String sendMessage(@RequestParam String username,
                              @RequestParam String message,
                              @RequestParam(required = false) String gender,
                              RedirectAttributes redirect) {
        String formattedMessage = username + ": " + message;
        chatMessageSender.sendMessage(formattedMessage);
        redirect.addFlashAttribute("username", username);
        redirect.addFlashAttribute("gender", gender);
        return "redirect:/chat";
    }
}
