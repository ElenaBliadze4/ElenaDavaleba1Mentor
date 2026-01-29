package task.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor  //shevqmnat konstruqtori response tokenistvis.
public class AuthorResponse {
    private String token;
}
