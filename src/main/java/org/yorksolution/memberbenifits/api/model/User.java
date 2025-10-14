package org.yorksolution.memberbenifits.api.model;

import lombok.Data;
import jakarta.persistence.*;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Entity
@Table(name = "users", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"auth_provider", "auth_sub"})
})
public class User {

    @Id
    @GeneratedValue
    private UUID id;

    @Column(name = "auth_provider", nullable = false)
    private String authProvider;     // e.g., "google", "okta", "auth0"

    @Column(name = "auth_sub", nullable = false)
    private String authSub;          // OIDC subject ("sub"), unique per provider

    @Column(nullable = false)
    private String email;            // from ID token

    @Column(name = "full_name")
    private String fullName;         // from ID token (optional)

    @Column(name = "picture_url")
    private String pictureUrl;       // profile picture from OIDC (optional)

    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "last_login_at")
    private OffsetDateTime lastLoginAt;

    @PrePersist
    protected void onCreate() {
        OffsetDateTime now = OffsetDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
        this.lastLoginAt = now;
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = OffsetDateTime.now();
    }

    // Convenience method to update last login
    public void updateLastLogin() {
        this.lastLoginAt = OffsetDateTime.now();
    }

    // Static factory method for creating new users from OIDC
    public static User fromOidcClaims(String authProvider, String authSub, String email, String fullName, String pictureUrl) {
        User user = new User();
        user.setAuthProvider(authProvider);
        user.setAuthSub(authSub);
        user.setEmail(email);
        user.setFullName(fullName);
        user.setPictureUrl(pictureUrl);
        return user;
    }

}
