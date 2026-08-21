package org.example.ustatop.controller;

import lombok.RequiredArgsConstructor;
import org.example.ustatop.dto.MasterRequestDto;
import org.example.ustatop.entity.Master;
import org.example.ustatop.service.MasterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/masters")
@RequiredArgsConstructor
public class MasterController {

    private final MasterService masterService;

    @PostMapping("/profile")
    public ResponseEntity<String> saveProfile(Principal principal, @RequestBody MasterRequestDto dto) {
        String response = masterService.saveOrUpdate(principal.getName(), dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<Master>> getAllMasters() {
        List<Master> masters = masterService.getAllMasters();
        return ResponseEntity.ok(masters);
    }
}
