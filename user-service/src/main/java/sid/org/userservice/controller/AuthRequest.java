    package sid.org.userservice.controller;

    import lombok.Data;   // ✅ OBLIGATOIRE

    @Data
    public class AuthRequest {
        private String username;
        private String password;
    }
