package com.tomato.medicalCore.controller;


import com.tomato.medicalCore.assistant.FanQieAgent;
import com.tomato.medicalCore.bean.ChatForm;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Tag(name = "番茄助手")
@RestController
@RequestMapping("/fanqie")
public class FanQieController {

    @Autowired
    private FanQieAgent fanQieAgent;

  @Operation(summary = "对话")
  @PostMapping(value = "/chat",produces = "text/stream;charset=utf-8")
    public Flux<String> chat(@RequestBody ChatForm chatForm){
        return fanQieAgent.chat(chatForm.getMemoryId(),chatForm.getMessage());
    }
}
