package com.dyma.game;

import java.util.ArrayList;
import java.util.List;

public class GuessGame {

    private final List<Character> secretWord =  new ArrayList<>(); // Pour recueillir la liste des caractères du mot secret
    private int lifePoints; // Nombre de vies du joueur
    private final List<Character> guessWord = new ArrayList<>(); // Progrès de l'utilisateur


    public GuessGame(String wordToGuess, int lifePoints) {
    }
}
