package mirframework.kongkong.app.member.adapter.out.crypto;

import lombok.RequiredArgsConstructor;
import mirframework.kongkong.app.member.application.port.out.CryptoPort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BCryptCryptoAdapter implements CryptoPort {

    private final PasswordEncoder passwordEncoder;

    @Override
    public String hashedPassword(String plainPassword) {
        return passwordEncoder.encode(plainPassword);
    }

    @Override
    public boolean matchesHashedPassword(String plainPassword, String hashedPassword) {
        return passwordEncoder.matches(plainPassword, hashedPassword);
    }
}
