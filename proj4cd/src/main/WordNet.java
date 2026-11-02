package main;

import edu.princeton.cs.algs4.In;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class WordNet {
    private Map<Integer, Set<String>> idToWords;
    private Map<String, Set<Integer>> wordToIds;
    private DirectedGraph graph;

    public WordNet(String synsetFilename, String hyponymFilename) {
        idToWords = new HashMap<>();
        wordToIds = new HashMap<>();
        graph = new DirectedGraph();
        readSynsets(synsetFilename);
        readHyponyms(hyponymFilename);
    }

    private void readSynsets(String filename) {
        In file = new In(filename);
        while (!file.isEmpty()) {
            String line = file.readLine();
            String[] parts = line.split(",", 3);
            int id = Integer.parseInt(parts[0]);
            String[] words = parts[1].split(" ");
            Set<String> synsetWords = new HashSet<>();
            for (String word : words) {
                synsetWords.add(word);
                wordToIds.putIfAbsent(word, new HashSet<>());
                wordToIds.get(word).add(id);
            }

            idToWords.put(id, synsetWords);
            graph.addNode(id);
        }

        file.close();
    }

    private void readHyponyms(String filename) {
        In file = new In(filename);
        while (file.hasNextLine()) {
            String line = file.readLine();
            String[] parts = line.split(",");
            int parent = Integer.parseInt(parts[0]);
            for (int i = 1; i < parts.length; i++) {
                int child = Integer.parseInt(parts[i]);
                graph.addEdge(parent, child);
            }
        }

        file.close();
    }

    public Set<String> getHyponyms(String word) {
        Set<String> result = new HashSet<>();

        if (!wordToIds.containsKey(word)) {
            return result;
        }
        Set<Integer> startIds = wordToIds.get(word);
        Set<Integer> reachableIds = graph.reachableFrom(startIds);
        for (int id : reachableIds) {
            result.addAll(idToWords.get(id));
        }

        return result;
    }

    public Set<String> getHyponyms(List<String> words) {
        Set<String> result = new HashSet<>();

        if (words.isEmpty()) {
            return result;
        }

        result.addAll(getHyponyms(words.get(0)));
        for (int i = 1; i < words.size(); i++) {
            Set<String> next = getHyponyms(words.get(i));
            result.retainAll(next);
        }

        return result;
    }
}
