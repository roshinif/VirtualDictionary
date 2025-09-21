package controller;

import model.Dictionary;

public class DictionaryController {
    private Dictionary dictionary;

    public DictionaryController() {
        dictionary = new Dictionary();
        // Temporary hardcoded words
        dictionary.addWord("mango", "A fruit that grows on trees.");
        dictionary.addWord("java", "A programming language.");
        dictionary.addWord("dictionary", "A collection of words and meanings.");
    }

    public String searchWord(String word) {
        try {
            return dictionary.search(word);
        } catch(Exception e) {
            return e.getMessage();
        }
    }

    public String addWord(String word, String meaning) {
        if(word.isEmpty() || meaning.isEmpty()) return "Word or meaning cannot be empty!";
        dictionary.addWord(word, meaning);
        return "Word added successfully!";
    }
}
