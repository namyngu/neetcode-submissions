// Time Taken: 53:19

class Solution {
    String topSort;
    public String foreignDictionary(String[] words) {
        // edge case
        if (words.length == 1) {
            String word = words[0];
            Set<Character> set = new HashSet<>();
            for (int i = 0; i < word.length(); i++) {
                set.add(word.charAt(i));
            }
            String res = "";
            for (char c : set) {
                res += c;
            }
            return res;
        }

        // build adj list
        Map<Character, Set<Character>> adj = new HashMap<>();
        for (int i = 0; i < words.length - 1; i++) {
            String word = words[i];
            String nxtWord = words[i + 1];
            // initialize all chars in both words
            for (int j = 0; j < word.length(); j++) {
                adj.putIfAbsent(word.charAt(j), new HashSet<>());
            }
            for (int j = 0; j < nxtWord.length(); j++) {
                adj.putIfAbsent(nxtWord.charAt(j), new HashSet<>());
            }

            int n = Math.min(word.length(), nxtWord.length());
            for (int j = 0; j < n; j++) {
                char c1 = word.charAt(j);
                char c2 = nxtWord.charAt(j);
                if (c1 == c2) {
                    if (j == nxtWord.length() - 1 && word.length() > nxtWord.length()) {
                        // [abc, ab]
                        return "";
                    }
                    continue;
                }
                else {
                    adj.get(c1).add(c2);
                    break;
                }
            }
        }

        // compute topological sort.
        topSort = "";
        Set<Character> visited = new HashSet<>();
        Set<Character> curPath = new HashSet<>();
        for (char c : adj.keySet()) {
            if (!postorder(c, visited, curPath, adj)) {
                return "";
            }
        }
        StringBuilder sb = new StringBuilder(topSort);
        topSort = sb.reverse().toString();
        return topSort;
    }

    public boolean postorder(char c, Set<Character> visited, Set<Character> curPath, Map<Character, Set<Character>> adj) {
        if (curPath.contains(c)) {
            return false;       // cycle detected
        }
        if (visited.contains(c)) {
            return true;
        }

        curPath.add(c);
        if (adj.get(c) != null) {
            for (char neigh : adj.get(c)) {
                if (!postorder(neigh, visited, curPath, adj)) {
                    return false;
                }
            }
        }

        visited.add(c);
        curPath.remove(c);
        topSort += c;
        return true;
    }
}
