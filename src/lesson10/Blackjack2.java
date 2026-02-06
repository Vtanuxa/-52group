package lesson10;

import java.util.ArrayList;
import java.util.Scanner;

public class Blackjack2 {
    private Deck deck = new Deck();
    private Dealer dealer = new Dealer();
    private ArrayList<Player> players = new ArrayList<>();

    public void start(int i) {
        int playersQuantity = 0;
        if (playersQuantity < 1) {
            System.out.println("Нельзя создать игру на " + playersQuantity + " игроков. Укажите количество больше 0.");
            return;
        }
        if (playersQuantity > 5) {
            System.out.println("Нельзя создать игру на " + playersQuantity + " игроков. Укажите количество менее 6.");
            return;
        }

        System.out.println("Приветствуем тебя в игре блек джек");

        // Создать игроков
        createPlayers(playersQuantity);

        // Раздать всем по 2 карты
        giveTwoCards();

        // Раздать дополнительные карты
        giveMoreCards();

        // Показать сколько у кого очков
        showPoints();

        // Найти и сказать кто победил
        findWinner();
    }

    private void createPlayers(int playersQuantity) {
        Scanner scanner = new Scanner(System.in);
        players.add(dealer);

        for (int playerNumber = 1; playerNumber <= playersQuantity; playerNumber++) {
            System.out.println("Игрок " + playerNumber + ", введите свое имя:");
            String name = scanner.nextLine();
            Player player = new Player(name);
            players.add(player);
        }
    }

    private void giveTwoCards() {
        for (Player player : players) {
            Card card1 = deck.getRandomCard();
            Card card2 = deck.getRandomCard();
            player.addCard(card1);
            player.addCard(card2);
        }
    }

    private void giveMoreCards() {
        for (Player player : players) {
            while (player.doYouNeedMoreCards()) {
                Card card = deck.getRandomCard();
                player.addCard(card);
            }
        }
    }

    private void showPoints() {
        for (Player player : players) {
            System.out.printf("Игрок %s набрал %d очков\n", player.getName(), player.getPoints());
        }
    }

    private void findWinner() {
        int maxPoints = 0;
        for (Player player : players) {
            int points = player.getPoints();
            if (points <= 21 && points > maxPoints) {
                maxPoints = points;
            }
        }
        
        if (dealer.getPoints() == maxPoints) {
            System.out.println("Дилер выиграл");
            return;
        }
        
        for (Player player : players) {
            if (player.getPoints() == maxPoints) {
                System.out.printf("Игрок с именем %s победил\n", player.getName());
            }
        }
    }
}