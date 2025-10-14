package org.yorksolution.memberbenifits.api.service;

import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.yorksolution.memberbenifits.api.model.User;
import org.yorksolution.memberbenifits.api.repository.UserRepository;

import java.time.OffsetDateTime;
import java.util.Map;
import java.util.Optional;

@Service
public class CustomOAuth2UserService implements OAuth2UserService<OidcUserRequest, OidcUser> {

    private final UserRepository userRepository;

    public CustomOAuth2UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUserService delegate = new OidcUserService();
        OidcUser oidcUser = delegate.loadUser(userRequest);

        // Extract OIDC claims
        Map<String, Object> attributes = oidcUser.getAttributes();
        String authProvider = userRequest.getClientRegistration().getRegistrationId();
        String authSub = oidcUser.getSubject();
        String email = oidcUser.getEmail();
        String name = oidcUser.getFullName();

        // Find or create user in database
        Optional<User> existingUser = userRepository.findByAuthProviderAndAuthSub(authProvider, authSub);
        User user;

        if (existingUser.isPresent()) {
            user = existingUser.get();
            user.setUpdatedAt(OffsetDateTime.now());
        } else {
            user = new User();
            user.setAuthProvider(authProvider);
            user.setAuthSub(authSub);
            user.setFullName(name);
            user.setEmail(email);
            user.setCreatedAt(OffsetDateTime.now());
            user.setUpdatedAt(OffsetDateTime.now());
            user.setLastLoginAt(OffsetDateTime.now());

            userRepository.save(user);
            // Optionally set full name and picture URL if available
        }

        userRepository.save(user);

        return oidcUser;
    }

    private void createMemberProfile(User user, String fullName, String email) {
        // This would create a Member entity linked to the User
        // Implementation depends on your MemberService
        // For now, we'll just save the user
    }
}