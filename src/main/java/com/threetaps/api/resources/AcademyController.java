package com.threetaps.api.resources;

import com.threetaps.api.dto.AcademyRequest;
import com.threetaps.api.dto.AcademyResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.UUID;

import com.threetaps.api.service.AcademyService;

@RestController
@RequestMapping("/academies")
@CrossOrigin(origins = "*")
public class AcademyController {

    private final AcademyService academyService;

    public AcademyController(AcademyService academyService) {
        this.academyService = academyService;
    }

    @PostMapping
    public ResponseEntity<AcademyResponse> create(@RequestBody AcademyRequest request,
                                              @RequestHeader("X-Owner-Id") UUID ownerId){
        AcademyResponse response = academyService.create(request, ownerId);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AcademyResponse> readById(@PathVariable UUID id) {
        AcademyResponse response = academyService.readById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);

    }
   

}