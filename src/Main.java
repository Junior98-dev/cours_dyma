import com.dyma.game.GuessGame;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Pour permettre au joueur de saisir un mot dans la console
        var Scanner =  new Scanner(System.in);
        // Pour retourner les mots aléatoires
        var randon = new Random();
        // Un tableau de String séparé par des spaces.
        var words = "abuser crottes fleches continental babiole etoile bougie coup coeur malade".split(" ");

        /**
         * wordToGuess est une variable de type string
         * Retourne un mot aléatoire du tableau words
         * ça taille est comprise en 0 et la taille du tableau
         * wordToGuess est le mot qu'il faut trouver
         */
        var wordToGuess = words[randon.nextInt(words.length)];

        /**
         * Game c'est le paramettre du jeu
         * Ll prend en paramettre en mot à trouver (wordToGuess) et le nombre de vies du jeu(10)
         */
        var game = new GuessGame(wordToGuess, 10);
    }
}
