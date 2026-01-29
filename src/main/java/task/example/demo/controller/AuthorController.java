package task.example.demo.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import task.example.demo.dto.AuthorRequest;
import task.example.demo.dto.AuthorResponse;
import task.example.demo.service.AuthorService;

@Tag(name="Authorization",description = "Registratsia da shesvla systemashi")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @Operation(summary = "registratsia",description = "daregistrireba")
    @PostMapping("/register")
    public ResponseEntity<String>register(@RequestBody AuthorRequest request){
        return ResponseEntity.ok(authorService.register(request));
    }

    @Operation(summary = "shesvla systemashi", description = "JWT tokesn abrunebs warmatebuli avtorizaciis shemtxvevashi")
    @PostMapping("/login")
    public ResponseEntity<AuthorResponse>login(@RequestBody AuthorRequest request) {
        return ResponseEntity.ok(authorService.login(request));
    }

}

