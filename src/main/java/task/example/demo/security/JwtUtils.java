package task.example.demo.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtUtils {
    private final String jwtSecret = "SecretKeyForTicketsDavalebaWithInterestingCharachteristics"; //secret key
    private final Key key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

    private final int jwtExpirationsMs = 86400000; // dro sasicocxlo ciklis

    public String generateToken(String username){  //(chemi tokeni)
        Date now = new Date();
        Date expirationDate = new Date(now.getTime() + jwtExpirationsMs);
        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(now)
                .setExpiration(expirationDate)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public boolean validateToken(String token){ // shevamowmebinot tokena , shecdoma ar iyos rom warmatebit gaiaros validacia
        try{
            Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token); // tokeni xelwerit jws xelweris gareshe jwt
            return true;
        }catch (JwtException e){
            return false;
        }
    }

    public String getUsernameFromToken(String token){ // amovigot saxeli rata amovicnot myidveli
        return Jwts.parserBuilder().setSigningKey(key).build()
                .parseClaimsJws(token).getBody().getSubject(); // tokeni xelwerit jws xelweris gareshe jwt
    }

}
