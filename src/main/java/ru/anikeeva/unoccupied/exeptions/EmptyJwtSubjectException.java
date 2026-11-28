package ru.anikeeva.unoccupied.exeptions;

public class EmptyJwtSubjectException extends IllegalStateException {
  public EmptyJwtSubjectException(String message) {
    super(message);
  }
}