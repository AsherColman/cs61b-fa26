package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HyponymsHandler extends NgordnetQueryHandler {
    private final WordNet wordNet;
    private final NGramMap nGramMap;

    public HyponymsHandler(WordNet wordNet, NGramMap nGramMap) {
        this.wordNet = wordNet;
        this.nGramMap = nGramMap;
    }

    @Override
    public String handle(NgordnetQuery q) {
        List<String> words = q.words();
        if (words.isEmpty()) {
            return "[]";
        }
        Set<String> hyponyms = wordNet.getHyponyms(words);
        List<String> sorted = new ArrayList<>(hyponyms);
        if (q.k() == 0) {
            Collections.sort(sorted);
            return sorted.toString();
        }

        Map<String, Double> counts = new HashMap<>();

        for (String word : hyponyms) {
            double total = 0.0;

            for (double count : nGramMap.countHistory(
                    word, q.startYear(), q.endYear()).values()) {
                total += count;
            }

            if (total > 0) {
                counts.put(word, total);
            }
        }

        List<String> ranked = new ArrayList<>(counts.keySet());
        ranked.sort((a, b) ->
                Double.compare(counts.get(b), counts.get(a)));

        int limit = Math.min(q.k(), ranked.size());
        List<String> result = new ArrayList<>(ranked.subList(0, limit));

        Collections.sort(result);
        return result.toString();
    }
}
