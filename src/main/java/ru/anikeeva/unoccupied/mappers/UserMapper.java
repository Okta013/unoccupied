package ru.anikeeva.unoccupied.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;
import ru.anikeeva.unoccupied.dtos.UserProfileResponse;
import ru.anikeeva.unoccupied.models.User;

@Mapper(componentModel = "Spring", nullValuePropertyMappingStrategy =
    NullValuePropertyMappingStrategy.IGNORE)
public interface UserMapper {
  UserProfileResponse fromUser(User user);
}