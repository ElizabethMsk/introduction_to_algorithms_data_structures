package pract13;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WordChain {
    private List<String> words;
    private List<String> resultChain;
    public WordChain(String fileName) {
        words = new ArrayList<>();
        resultChain = new ArrayList<>();
        readFile(fileName);}
    private void readFile(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line = br.readLine();
            if (line != null) {
                String[] parts = line.trim().split("\\s+");
                for (String w : parts) {
                    if (!w.isEmpty()) {
                        words.add(w);
                    }}}
        } catch (IOException e) {
            System.out.println("Error while reading file: " + e.getMessage());}}
    public String getLine() {
        if (words.isEmpty()) {
            return "";}
        boolean[] used = new boolean[words.size()];
        resultChain.clear();
        for (int i = 0; i < words.size(); i++) {
            resultChain.add(words.get(i));
            used[i] = true;
            if (buildChain(used)) {
                break;}
            resultChain.remove(resultChain.size() - 1);
            used[i] = false;}
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < resultChain.size(); i++) {
            sb.append(resultChain.get(i));
            if (i < resultChain.size() - 1) {
                sb.append(" ");}}
        return sb.toString();
    }
    private boolean buildChain(boolean[] used) {
        if (resultChain.size() == words.size()) {
            return true;}
        String lastWord = resultChain.get(resultChain.size() - 1);
        char lastChar = Character.toLowerCase(lastWord.charAt(lastWord.length() - 1));
        for (int i = 0; i < words.size(); i++) {
            if (!used[i]) {
                String nextWord = words.get(i);
                char firstChar = Character.toLowerCase(nextWord.charAt(0));
                if (firstChar == lastChar) {
                    resultChain.add(nextWord);
                    used[i] = true;
                    if (buildChain(used)) {
                        return true;
                    }
                    resultChain.remove(resultChain.size() - 1);
                    used[i] = false;}}}
        return false;}
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("File name: ");
        String fileName = scanner.nextLine().trim();
        WordChain wc = new WordChain(fileName);
        String chain = wc.getLine();
        if (chain.isEmpty()) {
            System.out.println("Unsuccessfully to build word chain");
        } else {
            System.out.println("Word chain:");
            System.out.println(chain);}
        scanner.close();}}