package ru.anikeeva.unoccupied.dtos;

import java.util.UUID;
import ru.anikeeva.unoccupied.enums.UserRole;
import ru.anikeeva.unoccupied.enums.UserStatus;

public record UserProfileResponse(
   UUID id,
   String nickname,
   String fullName,
   String email,
   UserRole role,
   UserStatus status
)
{}