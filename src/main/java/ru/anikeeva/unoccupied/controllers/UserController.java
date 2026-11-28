package ru.anikeeva.unoccupied.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.anikeeva.unoccupied.dtos.UserProfileResponse;
import ru.anikeeva.unoccupied.services.UserSyncService;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/users")
public class UserController {
  private final UserSyncService userSyncService;

  /**
   * GET /api/v1/users/me
   * @param principal Объект jwt, который внедряется аннотацией @AuthenticationPrincipal Spring Security.
   * @return UserProfileResponse с данными текущего пользователя
   */
  @GetMapping("/me")
  public UserProfileResponse getCurrentUser(@AuthenticationPrincipal Jwt principal) {
    return userSyncService.syncWithKeycloak(principal);
  }
}