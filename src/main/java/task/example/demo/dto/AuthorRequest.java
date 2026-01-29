package task.example.demo.dto;

import lombok.Data;

@Data  // avtomatiurad davagenerirot getterebi da seterebi
public class AuthorRequest {
    private String username;
    private String password;
}
