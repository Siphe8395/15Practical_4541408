
    import java.io.*;
import java.nio.file.*;
import java.util.*;

    public class Anagram2{

        public static String signature(String word) {
            char[] chars = word.toLowerCase().toCharArray();
            Arrays.sort(chars);
            return new String(chars);
        }

        public static void main(String[] args) {

            if (args.length != 1) {
                System.out.println("Usage: java Anagram1 <ulysess.text>");
                return;
            }

            String inputfile = args[0];
            Map<String, Integer> D = new HashMap<>();

            try (BufferedReader reader = new BufferedReader(new FileReader(inputfile))) {

                System.out.println("Data file: " + inputfile);

                String line;

                while ((line = reader.readLine()) != null) {
                    String[] words = line.split("\\s+");

                    for (String w : words) {

                        w = w.replaceAll("^[0-9(,.;:_.!?\\-\\[\\]\"]+|[0-9(,.;:_.!?\\-\\[\\]\"]+$", "");

                        if (w.isEmpty()) continue;

                        D.put(w, D.getOrDefault(w, 0) + 1);
                    }
                }

            } catch (IOException e) {
                System.out.println("File not found: " + inputfile);
                return;
            }

            // Build anagram groups
            Map<String, List<String>> A = new HashMap<>();

            for (String w : D.keySet()) {
                String sig = signature(w);
                A.putIfAbsent(sig, new ArrayList<>());
                A.get(sig).add(w);
            }

            // Write anagram rotations
            try (PrintWriter writer = new PrintWriter(new FileWriter("anagrams"))) {

                for (List<String> words : A.values()) {

                    if (words.size() > 1) {

                        writer.println(String.join(" ", words) + "\\\\");

                        List<String> rotated = new ArrayList<>(words);

                        for (int i = 0; i < words.size() - 1; i++) {
                            Collections.rotate(rotated, -1);
                            writer.println(String.join(" ", rotated) + "\\\\");
                        }
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();
            }

            // Sort results
            List<String> aa = new ArrayList<>();

            try {
                aa = Files.readAllLines(Paths.get("anagrams"));
                Collections.sort(aa);
            } catch (IOException e) {
                e.printStackTrace();
            }

            try {
                Files.createDirectories(Paths.get("latex"));

                PrintWriter tex = new PrintWriter(new FileWriter("latex/theAnagrams.tex"));

                String letter = "";

                for (String lemma : aa) {

                    char initial = lemma.charAt(0);

                    if (!letter.equalsIgnoreCase(String.valueOf(initial))) {
                        letter = String.valueOf(initial);

                        tex.println("\n\\vspace{14pt}");
                        tex.println("\\noindent\\textbf{\\Large " + Character.toUpperCase(initial) + "}\\\\*[+12pt]");
                    }

                    tex.print(lemma);
                }

                tex.close();

            } catch (IOException e) {
                e.printStackTrace();
            }

            try {
                Files.deleteIfExists(Paths.get("anagrams"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

