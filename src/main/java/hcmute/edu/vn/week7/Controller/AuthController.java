package hcmute.edu.vn.week7.Controller;

import hcmute.edu.vn.week7.DTO.AuthenticationRequest;
import hcmute.edu.vn.week7.DTO.AuthenticationResponse;
import hcmute.edu.vn.week7.DTO.SignUpRequest;
import hcmute.edu.vn.week7.Service.JwtService;
import hcmute.edu.vn.week7.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/signup")
    public ResponseEntity<UserDetails> signup(@RequestBody SignUpRequest request) {
        UserDetails user = userService.signup(request);  // Returns your custom User entity, which implements UserDetails
        return ResponseEntity.ok(user);  // Return as UserDetails
    }

    @PostMapping("/login")
    public ResponseEntity<AuthenticationResponse> login(@RequestBody AuthenticationRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new AuthenticationResponse(token));
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/profile")
    public String profilePage() {
        return "profile";
    }
}