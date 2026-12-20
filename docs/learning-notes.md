# Learning Notes: Project Evolution

## Initial design: before inheritance

The first version used separate classes for the human and computer players. Each class stored a name and mark and implemented its own move logic. Turn switching was handled explicitly.

## Improved design: inheritance and polymorphism

The final version introduces an abstract `Player` class. Both `HumanPlayer` and `AIPlayer` inherit the shared player identity (name and mark) and provide their own implementation of `makeMove()`.

The main game loop stores the current participant in a `Player` reference. This allows the same method call, `currentPlayer.makeMove(...)`, to execute the correct implementation depending on the actual object.

## Key learning

Inheritance provides a shared type for different player classes. Method overriding provides specialized behavior, and polymorphism allows the game loop to work with either player through the common parent type.
