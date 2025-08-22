package com.dyma.game;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GuessGame {

    private final List<Character> secretWord =  new ArrayList<>(); // Pour recueillir la liste des caractères du mot secret
    private int lifePoints; // Nombre de vies du joueur
    private final List<Character> guessWord = new ArrayList<>(); // Progrès de l'utilisateur
    private final Set<Character> guessedLetters = new HashSet<>();


    public GuessGame(String wordToGuess, int lifePoints) {
        // Alimentation du secretWord en itérant sur chaque caractère du wordToGuess
        for(char c : wordToGuess.toCharArray()){
            secretWord.add(c);
        }
        this.lifePoints = lifePoints;
        for(int index = 0; index < secretWord.size(); index++){
            this.guessWord.add('_');
        }
    }

    @Override
    public String toString() {
        return "GuessGame{" +
                "points de vie : " + lifePoints +
                " | mot à deviner : " + guessWord +
                " | caractères déja saisi : " + guessedLetters +
                '}';
    }


    /**
     *
     * @param letter
     * La methode guessLetters permet de verifier si le caractère saisi est présent dans le tableau secretWord et non dans guessWord
     * Puis itère sur secretWord pour trouver la position du caractère pour le placer au bon endroit dans le guessWord
     * Si le caractère n'est pas présent le joueur perd 1 point.
     */
    public void guessLetters(char letter) {
        guessedLetters.add(letter);
        if(secretWord.contains(letter) && !guessWord.contains(letter)){
            int index = 0;
            for(char c : secretWord){
                if(c == letter){
                    guessWord.set(index, c);
                }
                index++;
            }
        }else{
            lifePoints -= 1;
        }

    }

    public boolean isLost() {
        return lifePoints <= 0;
    }

    public boolean isWon() {
        return !guessWord.contains('_'); // Si guessWord ne contient plus '_' c'est que le joueur a trouvé tous les caractères du mot.
    }
}
