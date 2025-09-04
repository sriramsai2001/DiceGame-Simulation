package app;

import java.util.*;

public class ResultsDisplay {
    
    private final Map<Integer, Integer> scoreFrequencies;
    private final int totalSimulations;
    private final int numDice;
    private final double simulationTime;
    
    public ResultsDisplay(Map<Integer, Integer> scoreFrequencies, int totalSimulations, 
                         int numDice, double simulationTime) {
        this.scoreFrequencies = new HashMap<>(scoreFrequencies);
        this.totalSimulations = totalSimulations;
        this.numDice = numDice;
        this.simulationTime = simulationTime;
    }
    
    public void displayRequiredFormat() {
        System.out.println("Number of simulations was " + totalSimulations + " using " + numDice + " dice.");
        
        List<Integer> scores = new ArrayList<>(scoreFrequencies.keySet());
        Collections.sort(scores);
        
        for (int score : scores) {
            int count = scoreFrequencies.get(score);
            double frequency = (double) count / totalSimulations;
            System.out.printf("Total %d occurs %.2f occurred %.1f times.%n", 
                            score, frequency, (double) count);
        }
        
        System.out.printf("Total simulation took %.1f seconds.%n", simulationTime);
    }
    
    public void displayDetailedStats() {
        System.out.println("\n=== Detailed Statistics ===");
        System.out.println("Total games simulated: " + totalSimulations);
        
        if (scoreFrequencies.isEmpty()) {
            System.out.println("No data available.");
            return;
        }
        
        int minScore = Collections.min(scoreFrequencies.keySet());
        int maxScore = Collections.max(scoreFrequencies.keySet());
        System.out.println("Score range: " + minScore + " to " + maxScore);
        
        Map.Entry<Integer, Integer> mostCommon = scoreFrequencies.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(Map.entry(0, 0));
        System.out.println("Most common score: " + mostCommon.getKey() + 
                          " (occurred " + mostCommon.getValue() + " times)");
        
        double averageScore = scoreFrequencies.entrySet().stream()
                .mapToDouble(entry -> entry.getKey() * entry.getValue())
                .sum() / totalSimulations;
        System.out.printf("Average score: %.2f%n", averageScore);
        
        int zeroCount = scoreFrequencies.getOrDefault(0, 0);
        double zeroProbability = (double) zeroCount / totalSimulations;
        System.out.printf("Probability of scoring 0: %.4f (%.2f%%)%n", 
                         zeroProbability, zeroProbability * 100);
    }
    
    public void displayScoreDistribution() {
        System.out.println("\n=== Score Distribution Analysis ===");
        
        int[] ranges = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20};
        
        for (int i = 0; i < ranges.length - 1; i++) {
            int rangeStart = ranges[i];
            int rangeEnd = ranges[i + 1] - 1;
            
            int countInRange = 0;
            for (int score = rangeStart; score <= rangeEnd; score++) {
                countInRange += scoreFrequencies.getOrDefault(score, 0);
            }
            
            if (countInRange > 0) {
                double percentage = (double) countInRange / totalSimulations * 100;
                System.out.printf("Scores %d-%d: %d games (%.2f%%)%n", 
                                rangeStart, rangeEnd, countInRange, percentage);
            }
        }
        
        // Check for scores above 20
        int highScores = 0;
        for (int score : scoreFrequencies.keySet()) {
            if (score > 20) {
                highScores += scoreFrequencies.get(score);
            }
        }
        
        if (highScores > 0) {
            double percentage = (double) highScores / totalSimulations * 100;
            System.out.printf("Scores 21+: %d games (%.2f%%)%n", highScores, percentage);
        }
    }
    
    public void displayConfiguration() {
        System.out.println("=== Configuration ===");
        System.out.println(DiceGameConfig.getConfigSummary());
        System.out.println("Configuration valid: " + DiceGameConfig.isValid());
    }
    
    public void displayAll() {
        displayConfiguration();
        System.out.println("\n" + "=".repeat(50));
        displayRequiredFormat();
        displayDetailedStats();
        displayScoreDistribution();
    }
}
