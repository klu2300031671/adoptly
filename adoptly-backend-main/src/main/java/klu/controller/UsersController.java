package klu.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import klu.model.JWTManager;
import klu.model.Users;
import klu.model.UsersManager;
import klu.service.EmailService;  // ✅ Assuming you created EmailService

@RestController
@RequestMapping("/users")
@CrossOrigin(origins = "*")
public class UsersController {

    @Autowired
    private UsersManager usersManager;

    @Autowired
    private JWTManager jwtManager;

    @Autowired
    private EmailService emailService;

    @PostMapping("/signup")
    public String signup(@RequestBody Users user) {
        return usersManager.addUsers(user);
    }

    @PostMapping("/signin")
    public String signin(@RequestBody Users user) {
        return usersManager.validateCredentials(user.getEmail(), user.getPassword());
    }

    @PostMapping("/getfullname")
    public String getFullname(@RequestBody Map<String, String> data) {
        String token = data.get("token");
        if (token == null || token.isEmpty() || jwtManager.validateToken(token).equals("401")) {
            return "401::Unauthorized";
        }
        return usersManager.getFullname(token);
    }

    // ✅ Forgot Password API
    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestBody Map<String, String> data) {
        String email = data.get("email");
        if (email == null || email.isEmpty()) {
            return "400::Email is required";
        }

        String response = usersManager.forgotPassword(email);
        String[] parts = response.split("::");

        if (parts[0].equals("200")) {
            String tempPassword = parts[1];
            emailService.sendEmail(
                email,
                "Adoptly - Password Reset",
                "Your temporary password is: " + tempPassword + 
                "\nPlease login and change it immediately."
            );
            return "200::Temporary password sent to your email.";
        } else {
            return response; // e.g., 404::Email not found
        }
    }
}
