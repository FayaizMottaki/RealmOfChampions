# Realm of Champions

Realm of Champions is a small, turn-based battle game written in Java and JavaFX. Choose a hero, face a Goblin or an Orc, and use attacks, special abilities, or healing potions until one fighter wins.

The desktop game is the configured application. A separate console interface is also included.

## Run the game

The project uses Gradle and requires Java 27 and JavaFX 21. Run these commands from the project directory:

```sh
gradle run
```

`gradle run` launches `com.realmofchampions.ui.GameApp`, the JavaFX application. To compile the source without launching the game:

```sh
gradle compileJava
```

`com.realmofchampions.Main` is an alternate console entry point. It is not the main class configured for Gradle; run it directly from an IDE as a Java application.

There are currently no automated test source files in the project. The Gradle `test` task therefore has no tests to run.

## How the game is organized

The project uses an MVC-inspired structure: views gather player input and show the game, `BattleController` applies battle rules, and model objects hold fighter and item state. The views read model data directly, so this is a lightweight separation rather than a strict MVC implementation.

### Desktop execution flow

```text
GameApp starts JavaFX
  → SelectionView creates the chosen hero, enemy, and two potions
  → GameApp creates BattleController and BattleView
  → BattleView sends the player's action to BattleController
  → Controller updates fighter state and the battle log
  → ArenaCanvas animates the action
  → BattleView refreshes the display and the enemy takes its turn
  → Victory or defeat shows the Play Again button
```

`BattleController` owns the current turn/result state. Each `Character` owns its health and inventory. Fighter classes that implement `SpecialAbility` also own their cooldown. `BattleLog` stores combat messages and prints them to the console.

There is no continuous custom game loop in the desktop version. JavaFX button events trigger actions, and JavaFX timelines animate them. The console version in `Main` has its own input loop but uses the same controller and model classes.

## Main code areas

| Package or file | Responsibility |
|---|---|
| `ui/GameApp.java` | JavaFX entry point; switches between selection and battle screens. |
| `ui/SelectionView.java` | Shows hero and enemy choices, creates the selected fighters, and gives the hero two potions. |
| `ui/BattleView.java` | Shows health, status, actions, and the battle log; connects button actions to the controller. |
| `ui/ArenaCanvas.java` | Draws the arena and fighters and animates attacks and healing. |
| `controller/BattleController.java` | Applies hero and enemy actions, enforces turn order, checks battle results, and records events. |
| `model/Character.java` | Shared fighter state and behavior: health, attack stats, inventory, damage, healing, and alive checks. |
| `model/Warrior.java`, `Archer.java`, `Mage.java` | Hero types with their own basic and special attacks. |
| `model/Goblin.java`, `Orc.java` | Enemy types; the Orc also has a special ability. |
| `model/Item.java`, `HealthPotion.java` | Item abstraction and the concrete healing potion. |
| `model/BattleState.java` | Possible turn and result values: hero turn, enemy turn, victory, and defeat. |
| `interfaces/Attackable.java` | Contract for attacking, taking damage, and checking whether a fighter is alive. |
| `interfaces/SpecialAbility.java` | Contract for using a special ability and checking whether it is available. |
| `util/BattleLog.java` | Stores battle messages and writes them to standard output. |
| `Main.java` | Alternate console interface and its battle loop. |

## Object-oriented design in this project

- **Abstraction:** `Character` shares fighter state and behavior. `Item` defines the common item interface through its abstract `use` method.
- **Inheritance:** `Warrior`, `Archer`, `Mage`, `Goblin`, and `Orc` extend `Character`; `HealthPotion` extends `Item`.
- **Interfaces:** `Character` implements `Attackable`. `Warrior`, `Archer`, `Mage`, and `Orc` implement `SpecialAbility`; Goblin does not need a special attack.
- **Polymorphism:** The controller works with `Character` and `Item` references. Calls such as `attack()` and `use()` run the concrete object's implementation.
- **Encapsulation:** Character state is accessed through methods by the controller and views. The inventory getter returns a copy; inventory changes go through `addItem` and `removeItem`.

## Project layout

```text
src/main/java/com/realmofchampions/
├── Main.java
├── controller/
│   └── BattleController.java
├── interfaces/
│   ├── Attackable.java
│   └── SpecialAbility.java
├── model/
│   ├── Archer.java
│   ├── BattleState.java
│   ├── Character.java
│   ├── Goblin.java
│   ├── HealthPotion.java
│   ├── Item.java
│   ├── Mage.java
│   ├── Orc.java
│   └── Warrior.java
├── ui/
│   ├── ArenaCanvas.java
│   ├── BattleView.java
│   ├── GameApp.java
│   └── SelectionView.java
└── util/
    └── BattleLog.java
```

`build.gradle` configures the Java toolchain, JavaFX modules, and the JavaFX application entry point.

## Current scope

The arena is drawn with JavaFX canvas shapes; there are no external image or audio assets. The project does not currently include physics, collision detection, saving/loading, scoring, progression, networking, or automated tests.
