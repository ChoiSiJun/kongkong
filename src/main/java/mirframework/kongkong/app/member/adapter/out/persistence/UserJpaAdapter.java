package mirframework.kongkong.app.member.adapter.out.persistence;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import mirframework.kongkong.app.member.adapter.out.persistence.entity.UserEntity;
import mirframework.kongkong.app.member.application.port.out.UserPersistencePort;
import mirframework.kongkong.app.member.domain.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class UserJpaAdapter implements UserPersistencePort {

    private final UserJpaRepository userJpaRepository;

    private final UserJpaMapper userJpaMapper;

     /** ?�용???�??*/
    @Override
    public User saveUser(User user) {
        UserEntity userEntity = userJpaMapper.toEntity(user);
        return userJpaMapper.toDomain(userJpaRepository.save(userEntity));
    }

    /** ?�용??조회 */
    @Override
    public Optional<User> getUserById(Long id) {
        return userJpaRepository.findById(id)
                .map(userJpaMapper::toDomain);

    }

    /** ?�용????�� */
    @Override
    public void deleteUser(Long id) {
        userJpaRepository.deleteById(id);
    }
}
