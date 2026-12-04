package com.realmofchampions.ui;

import com.realmofchampions.model.*;
import com.realmofchampions.model.Character;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

import java.util.function.BiConsumer;

public class SelectionView extends VBox {
    private final ComboBox<String> heroBox;
    private final ComboBox<String> enemyBox;

    public SelectionView(BiConsumer<Character, Character> onStartBattle) {
        setSpacing(15);
        setPadding(new Insets(30));
        setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Realm of Champions");
        titleLabel.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Label heroLabel = new Label("Choose Your Hero:");
        heroBox = new ComboBox<>();
        heroBox.getItems().addAll(
            "Warrior - Arthur (250 HP, 20 ATK)",
            "Archer - Robin (220 HP, 22 ATK)",
            "Mage - Merlin (190 HP, 24 ATK)"
        );
        heroBox.getSelectionModel().selectFirst();

        Label enemyLabel = new Label("Choose Your Opponent:");
        enemyBox = new ComboBox<>();
        enemyBox.getItems().addAll(
            "Sneaky Goblin (120 HP, 12 ATK)",
            "Brutal Orc (230 HP, 16 ATK)",
            "Ancient Dragon (300 HP, 18 ATK)"
        );
        enemyBox.getSelectionModel().selectFirst();

        Button startButton = new Button("Start Battle");
        startButton.setStyle("-fx-font-size: 15px; -fx-padding: 8 20;");
        startButton.setOnAction(e -> startSelectedBattle(onStartBattle));

        getChildren().addAll(titleLabel, heroLabel, heroBox, enemyLabel, enemyBox, startButton);
    }

    private void startSelectedBattle(BiConsumer<Character, Character> onStartBattle) {
        Character hero = createSelectedHero();
        hero.addItem(new HealthPotion());
        hero.addItem(new HealthPotion());

        Character enemy = createSelectedEnemy();
        onStartBattle.accept(hero, enemy);
    }

    private Character createSelectedHero() {
        int index = heroBox.getSelectionModel().getSelectedIndex();
        return switch (index) {
            case 1 -> new Archer("Robin");
            case 2 -> new Mage("Merlin");
            default -> new Warrior("Arthur");
        };
    }

    private Character createSelectedEnemy() {
        int index = enemyBox.getSelectionModel().getSelectedIndex();
        return switch (index) {
            case 1 -> new Orc("Grom the Orc");
            case 2 -> new Dragon("Ignis the Dragon");
            default -> new Goblin("Sneaky Goblin");
        };
    }
}
