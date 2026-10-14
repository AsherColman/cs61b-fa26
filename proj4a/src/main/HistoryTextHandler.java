package main;

import browser.NgordnetQuery;
import browser.NgordnetQueryHandler;

public class HistoryTextHandler extends NgordnetQueryHandler {

    private NGramMap ngm;
    public HistoryTextHandler(NGramMap map) {
        ngm = map;
    }

    @Override
    public String handle(NgordnetQuery q) {
        StringBuilder result = new StringBuilder();
        for (String word : q.words()) {
            TimeSeries history = ngm.weightHistory(
                    word, q.startYear(), q.endYear());
            result.append(word)
                    .append(": ")
                    .append(history.toString())
                    .append("\n");
        }
        return result.toString();
    }
}
