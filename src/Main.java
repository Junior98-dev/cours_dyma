import com.dyma.game.GuessGame;

import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Pour retourner les mots aléatoires
        final var randon = new Random();
        // Un tableau de String séparé par des spaces.
        final var words = "abuser crottes fleches continental babiole etoile bougie coup coeur malade".split(" ");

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

        System.out.println("Début du jeu pendu!");
        while (true) {
            System.out.println(game);
            final var letter = scanLetter("Entrez une lettre : "); // Récupérer le premier caractère de la chaine entrée

            game.guessLetters(letter);
            if(game.isLost()){
                //Affichage de l'état du jeu
                System.out.println(game);
                System.out.println("Perdu !");
            }
            if(game.isWon()){
                System.out.println(game);
                System.out.println("Gagné !");
            }
            if(game.isLost() || game.isWon()){
                var replayAnswer = scanLetter("Voulez-vous rejouer ?");
                if(replayAnswer == 'y' || replayAnswer == 'Y' || replayAnswer == 'o' || replayAnswer == 'O') {
                    wordToGuess = words[randon.nextInt(words.length)];
                    game = new GuessGame(wordToGuess, 10);

                }else{
                    break;
                }
            }


        }
    }

    private static char scanLetter(String question) {
        // Pour permettre au joueur de saisir un mot dans la console
        final var scanner =  new Scanner(System.in);
        Character letter = null;

        do {
            System.out.println(question);
            var input = scanner.nextLine();
            if(input.length() == 1) {
                letter = input.charAt(0);
            }
        }while(letter == null);
        return letter;
    }
}
