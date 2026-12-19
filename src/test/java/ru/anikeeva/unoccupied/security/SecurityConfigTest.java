package ru.anikeeva.unoccupied.security;

import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import ru.anikeeva.unoccupied.controllers.UserController;
import ru.anikeeva.unoccupied.services.UserSyncService;

@WebMvcTest(UserController.class)
@Import(SecurityConfig.class)
public class SecurityConfigTest {

  @Autowired
  private MockMvc mockMvc;

  @MockitoBean
  private UserSyncService userSyncService;

  @Test
  void shouldReturn401WhenAnonymousAccessMe() throws Exception {
    mockMvc.perform(get("/api/v1/users/me"))
        .andExpect(status().isUnauthorized());
  }

  @Test
  void shouldAllowUserToAccessMe() throws Exception {
    mockMvc.perform(get("/api/v1/users/me")
        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_USER")))
    ).andExpect(status().isOk());
  }

  @Test
  void shouldAllowAdminToAccessMe() throws Exception {
    mockMvc.perform(get("/api/v1/users/me")
        .with(jwt().authorities(new SimpleGrantedAuthority("ROLE_ADMIN")))
    ).andExpect(status().isOk());
  }
}