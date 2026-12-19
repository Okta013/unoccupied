package ru.anikeeva.unoccupied.services;

import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.anikeeva.unoccupied.dtos.UserProfileResponse;
import ru.anikeeva.unoccupied.exeptions.EmptyJwtSubjectException;
import ru.anikeeva.unoccupied.mappers.UserMapper;
import ru.anikeeva.unoccupied.models.User;
import ru.anikeeva.unoccupied.repositories.UserRepository;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserSyncService {
  private final UserRepository userRepository;
  private final UserMapper userMapper;

  /**
   * Синхронизирует данные из БД с данными из Keycloak.
   * Реализует upsert
   * @param jwt Объект токена, прошедший валидацию Spring Security
   * @return Актуальная сущность пользователя из БД
   */
  @Transactional
  public UserProfileResponse syncWithKeycloak(Jwt jwt) {
    String subject = jwt.getSubject();
    if (subject == null) {
      throw new EmptyJwtSubjectException("JWT-токен не содержит клейм sub");
    }

    UUID userId = UUID.fromString(subject);
    log.debug("Синхронизация пользователя с id: {}", userId);
    User user = userRepository.findById(userId).orElseGet(
        () -> {
          log.debug("Создание нового пользователя с id: {}", userId);
          User newUser = new User();
          newUser.setId(userId);
          return newUser;
        }
    );

    String email = jwt.getClaimAsString("email");
    String fullName = jwt.getClaimAsString("name");
    String preferredUsername = jwt.getClaimAsString("preferred_username");

    if (email != null && !email.equals(user.getEmail())) {
      log.debug("Обновление адреса электронной почты для пользователя {}: {} -> {}",
          userId, user.getEmail(), email);
      user.setEmail(email);
    }

    if (fullName != null && !fullName.equals(user.getFullName())) {
      log.debug("Обновление полного имени для пользователя {}: {} -> {}",
          userId, user.getFullName(), fullName);
      user.setFullName(fullName);
    }

    if (user.getNickname() == null && preferredUsername != null) {
      user.setNickname(preferredUsername);
    }

    userRepository.save(user);

    return userMapper.fromUser(user);
  }
}