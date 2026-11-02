package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public class HyponymsHandler extends NgordnetQueryHandler {
    private final WordNet wordNet;

    public HyponymsHandler(WordNet wordNet) {
        this.wordNet = wordNet;
    }

    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        if (words.isEmpty()) {
            return "[]";
        }
        Set<String> hyponyms = wordNet.getHyponyms(words);
        List<String> sorted = new ArrayList<>(hyponyms);
        Collections.sort(sorted);

        return sorted.toString();
    }
}
