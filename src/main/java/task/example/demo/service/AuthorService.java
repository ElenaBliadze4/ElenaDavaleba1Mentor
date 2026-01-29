package task.example.demo.service;


import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import task.example.demo.dto.AuthorRequest;
import task.example.demo.dto.AuthorResponse;
import task.example.demo.entity.User;
import task.example.demo.repository.UserRepository;
import task.example.demo.security.JwtUtils;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public String register(AuthorRequest request){ //registraciis gavlis
        if (userRepository.findByUsername(request.getUsername()).isPresent()){
            return "Error, Username is already in use, choose another option!";
        }

        String encodedPassword = passwordEncoder.encode(request.getPassword()); //shemovagdot hashi
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(encodedPassword);
        user.setRole("Role_User");

        userRepository.save(user);
        return "User registered and saved successfully!";

    }

    //salogined logika

    public AuthorResponse login(AuthorRequest request){
        User user = userRepository.findByUsername(request.getUsername()).orElseThrow(()->new RuntimeException("User not found."));


        if (passwordEncoder.matches(request.getPassword(), user.getPassword())){

            String token = jwtUtils.generateToken(user.getUsername());
            return new AuthorResponse(token);
        }else{
            throw new RuntimeException("Invalid password");
        }

    }

}
