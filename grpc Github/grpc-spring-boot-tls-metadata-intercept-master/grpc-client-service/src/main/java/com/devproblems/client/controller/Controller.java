package com.devproblems.client.controller;

import com.devproblems.client.service.ClientService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
@AllArgsConstructor
public class Controller {

    final ClientService ClientService;

    @GetMapping("/uppercase/{lowercase}")
    public ResponseEntity<String> getUpperCase(@PathVariable String lowercase) {
        return ResponseEntity.ok(ClientService.getUpperCase(lowercase));
    }

}
