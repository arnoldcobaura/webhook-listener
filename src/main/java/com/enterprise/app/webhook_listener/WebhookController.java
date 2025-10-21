package com.enterprise.app.webhook_listener;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    @PostMapping("/receive")
    public String receiveEvent(@RequestBody String payload) {
        System.out.println("Evento recibido vía WebHook: " + payload);
        return "WebHook recibido correctamente";
    }
}
