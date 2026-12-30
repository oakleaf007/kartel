package com.kartel.admin.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.kartel.admin.dto.AdminBootstrapRequest;
import com.kartel.admin.dto.AdminBootstrapResponse;
import com.kartel.admin.service.AdminBootstrapService;

@RestController
@RequestMapping("/api/v1/admin")
@Validated
public class AdminBootstrapController {

    private final AdminBootstrapService bootstrapService;

    public AdminBootstrapController(
            AdminBootstrapService bootstrapService) {
        this.bootstrapService = bootstrapService;
    }

    @PostMapping("/bootstrap")
    public ResponseEntity<AdminBootstrapResponse> bootstrap(
            @RequestHeader(
                value = "X-Bootstrap-Key",
                required = false
            ) String bootstrapKey,

            @Valid @RequestBody AdminBootstrapRequest request) {

        AdminBootstrapResponse response =
                bootstrapService.bootstrap(bootstrapKey, request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
}