package hcmute.edu.vn.week7.DTO;

import lombok.Data;

@Data
public class SignUpRequest {
    private String name;
    private String email;
    private String password;
    private String roles;
}
