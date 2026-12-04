package com.realmofchampions;

import com.realmofchampions.controller.BattleController;
import com.realmofchampions.model.*;
import com.realmofchampions.model.Character;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Character hero = selectHero(scanner);
        hero.addItem(new HealthPotion());
        hero.addItem(new HealthPotion());

        Character enemy = selectEnemy(scanner);
        BattleController controller = new BattleController(hero, enemy);

        System.out.println("\nA wild " + enemy.getName() + " appears!\n");
        runBattle(scanner, controller, hero, enemy);
        printBattleResult(controller, enemy);
        scanner.close();
    }

    private static Character selectHero(Scanner scanner) {
        System.out.println("=== WELCOME TO REALM OF CHAMPIONS ===");
        System.out.println("Select your hero class:");
        System.out.println("1. Warrior (High Health)");
        System.out.println("2. Archer (Balanced)");
        System.out.println("3. Mage (High Damage)");
        System.out.print("Choice: ");

        int choice = scanner.hasNextInt() ? scanner.nextInt() : 1;

        return switch (choice) {
            case 1 -> new Warrior("Arthur");
            case 2 -> new Archer("Robin");
            case 3 -> new Mage("Merlin");
            default -> new Warrior("Arthur");
        };
    }

    private static Character selectEnemy(Scanner scanner) {
        System.out.println("\nSelect your opponent:");
        System.out.println("1. Sneaky Goblin (Easy)");
        System.out.println("2. Brutal Orc (Hard)");
        System.out.println("3. Ancient Dragon (Boss)");
        System.out.print("Choice: ");

        int enemyChoice = scanner.hasNextInt() ? scanner.nextInt() : 1;
        return switch (enemyChoice) {
            case 2 -> new Orc("Grom the Orc");
            case 3 -> new Dragon("Ignis the Dragon");
            default -> new Goblin("Sneaky Goblin");
        };
    }

    private static void runBattle(Scanner scanner, BattleController controller,
                                  Character hero, Character enemy) {
        while (controller.getCurrentState() == BattleState.HERO_TURN
                || controller.getCurrentState() == BattleState.ENEMY_TURN) {
            if (controller.getCurrentState() == BattleState.HERO_TURN) {
                takeHeroTurn(scanner, controller, hero, enemy);
            } else if (controller.getCurrentState() == BattleState.ENEMY_TURN) {
                System.out.println("\n--- ENEMY TURN ---");
                controller.executeEnemyTurn();
            }
        }
    }

    private static void takeHeroTurn(Scanner scanner, BattleController controller,
                                    Character hero, Character enemy) {
        System.out.println("\n--- YOUR TURN ---");
        System.out.println(hero.getName() + " HP: " + hero.getHealth() + "/" + hero.getMaxHealth());
        System.out.println(enemy.getName() + " HP: " + enemy.getHealth() + "/" + enemy.getMaxHealth());
        System.out.println("1. Basic Attack");
        System.out.println("2. Special Ability");
        System.out.println("3. Use Health Potion (" + hero.getInventory().size() + " left)");
        System.out.print("Action: ");
        int action = scanner.hasNextInt() ? scanner.nextInt() : 1;

        if (action == 2) {
            controller.executeHeroSpecial();
        } else if (action == 3) {
            if (hero.hasItems()) {
                Item itemToUse = hero.getInventory().get(0);
                controller.useItem(itemToUse);
            } else {
                System.out.println("No items left in inventory!");
            }
        } else {
            controller.executeHeroAttack();
        }
    }

    private static void printBattleResult(BattleController controller, Character enemy) {
        if (controller.getCurrentState() == BattleState.VICTORY) {
            System.out.println("\n*** VICTORY! You defeated " + enemy.getName() + "! ***");
        } else {
            System.out.println("\n*** DEFEAT! You were slain... ***");
        }
    }
}
