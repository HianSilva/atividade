package com.hiansil.atividade;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class MainController {

    @GetMapping("/welcome")
    public ResponseEntity welcome() {
        return ResponseEntity.ok("Bem vindo!");
    }

    @PostMapping("/hello")
    public ResponseEntity helloMessage(@RequestBody StudentModel student) {
        return ResponseEntity.ok("Olá, " + student.getName() + "!");
    }

}
