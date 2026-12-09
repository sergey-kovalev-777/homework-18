package org.skypro.skyshop.search;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class SearchEngine {
    private final List<Searchable> searchables = new LinkedList<>();


    public SearchEngine() {
    }


    public void add(Searchable searchable) {
        searchables.add(searchable);
    }


    public Map<String, Searchable> search(String query) {
        Map<String, Searchable> results = new TreeMap<>();
        String queryLower = query.toLowerCase();

        for (Searchable searchable : searchables) {
            String termLower = searchable.getSearchTerm().toLowerCase();
            if (termLower.contains(queryLower)) {
                results.put(searchable.getSearchTerm(), searchable);
            }
        }
        return results;
    }


    public Searchable findBest(String search) throws BestResultNotFound {
        Searchable best = null;
        int bestCount = 0;
        String queryLower = search.toLowerCase();

        for (Searchable searchable : searchables) {
            int count = countOccurrences(searchable.getSearchTerm().toLowerCase(), queryLower);
            if (count > bestCount) {
                best = searchable;
                bestCount = count;
            }
        }

        if (best == null) {
            throw new BestResultNotFound(search);
        }
        return best;
    }


    private int countOccurrences(String str, String substring) {
        int count = 0;
        int index = 0;
        int substringIndex = str.indexOf(substring, index);
        while (substringIndex != -1) {
            count++;
            index = substringIndex + substring.length();
            substringIndex = str.indexOf(substring, index);
        }
        return count;
    }


}
