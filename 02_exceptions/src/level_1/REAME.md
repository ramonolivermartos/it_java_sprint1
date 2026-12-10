## Saps què significa això? Quina diferència hi ha entre una excepció verificada (checked) i una no verificada (unchecked) com RuntimeException?

- The key difference is that a checked exception forces us, at compile time,
  to handle it (either catch it or declare it with throws), whereas an unchecked
  exception doesn't require us to handle it: if it is thrown and nobody catches
  it, the application simply crashes.

- Checked exceptions are used for external errors we can't control, such as
  reading files or accessing databases; unchecked exceptions are used for errors
  that could have been prevented by validating the code, such as checking an
  index before using it.

- In this exercise, changing EmptySaleException from Exception to
  RuntimeException doesn't change its behaviour at runtime; it only removes
  the compiler's obligation to declare or catch it.