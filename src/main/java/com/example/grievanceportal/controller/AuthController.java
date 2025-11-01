package com.example.grievanceportal.controller;

import com.example.grievanceportal.entity.User;
import com.example.grievanceportal.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/users")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody Map<String, String> req) {
        return ResponseEntity.ok(authService.signup(
                req.get("fullname"),
                req.get("email"),
                req.get("password"),
                req.get("role")
        ));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(@RequestBody Map<String, String> req) {
        return ResponseEntity.ok(authService.verifyOtp(req.get("email"), req.get("otp")));
    }

    @PostMapping("/signin")
    public ResponseEntity<String> signin(@RequestBody Map<String, String> req) {
        return ResponseEntity.ok(authService.signin(req.get("email"), req.get("password")));
    }

    @GetMapping("/forgetpassword/{email}")
    public ResponseEntity<String> forgetPassword(@PathVariable String email) {
        return ResponseEntity.ok(authService.forgetPassword(email));
    }

    @PostMapping("/getprofile")
    public ResponseEntity<?> getProfile(@RequestBody Map<String, String> req) {
        String token = req.get("csrid");
        User user = authService.getProfile(token);
        if (user == null) return ResponseEntity.status(401).body("401::Invalid token");

        Map<String, String> resp = Map.of(
                "fullname", user.getFullname(),
                "email", user.getEmail(),
                "role", user.getRole()
        );
        return ResponseEntity.ok(resp);
    }

    @PostMapping("/change-password")
    public ResponseEntity<String> changePassword(@RequestBody Map<String, String> req) {
        return ResponseEntity.ok(authService.changePassword(
                req.get("csrid"),
                req.get("oldPassword"),
                req.get("newPassword")
        ));
    }
}
