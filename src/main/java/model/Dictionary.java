package model;

import java.util.HashMap;

public class Dictionary {
    private HashMap<String, String> data;

    public Dictionary() {
        data = new HashMap<>();
    }

    public void addWord(String word, String meaning) {
        data.put(word.toLowerCase(), meaning);
    }

    public String search(String word) throws Exception {
        if(word == null || word.isEmpty()) throw new Exception("Word cannot be empty!");
        String meaning = data.get(word.toLowerCase());
        if(meaning == null) throw new Exception("Word not found!");
        return meaning;
    }
}
