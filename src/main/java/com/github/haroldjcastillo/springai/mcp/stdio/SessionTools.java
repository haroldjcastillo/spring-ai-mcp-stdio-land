package com.github.haroldjcastillo.springai.mcp.stdio;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.asm.TypeReference;
import org.springframework.stereotype.Component;

@Component
public class SessionTools {

  private static final Logger log = LoggerFactory.getLogger(SessionTools.class);
  private final ObjectMapper objectMapper;

  private List<Session> sessions = new ArrayList<>();

  public SessionTools(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  @Tool(name = "spring-io-session", description = "Loads sessions from Spring I/O 2025")
  public List<Session> findAllSessions() {
    return sessions;
  }

  @PostConstruct
  public void init() {
    log.info("Loading sessions from Spring I/O 2025");
    try (InputStream inputStream = TypeReference.class.getResourceAsStream("/sessions.json")) {
      var conference = objectMapper.readValue(inputStream, Conference.class);
      this.sessions = conference.sessions();
    } catch (IOException e) {
      throw new RuntimeException("Unable to load sessions from Spring I/O 2025");
    }
  }
}
