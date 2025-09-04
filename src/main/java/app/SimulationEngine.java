package app;

import java.util.*;

public class SimulationEngine {
    
    private final DiceGameInterface game;
    private final Map<Integer, Integer> scoreFrequencies;
    private long simulationStartTime;
    private long simulationEndTime;
    
    public SimulationEngine(DiceGameInterface game) {
        this.game = game;
        this.scoreFrequencies = new HashMap<>();
    }
    
    public void runSimulation(int numSimulations) {
        if (DiceGameConfig.ENABLE_PERFORMANCE_LOGGING) {
            System.out.println("Starting simulation with " + numSimulations + " games...");
        }
        
        simulationStartTime = System.currentTimeMillis();
        scoreFrequencies.clear();
        
        for (int i = 0; i < numSimulations; i++) {
            int gameScore = game.simulateSingleGame();
            scoreFrequencies.put(gameScore, scoreFrequencies.getOrDefault(gameScore, 0) + 1);
            
            if (DiceGameConfig.ENABLE_PERFORMANCE_LOGGING && (i + 1) % 1000 == 0) {
                System.out.println("Completed " + (i + 1) + " simulations...");
            }
        }
        
        simulationEndTime = System.currentTimeMillis();
    }
    
    public Map<Integer, Integer> getResults() {
        return new HashMap<>(scoreFrequencies);
    }
    
    public double getSimulationDuration() {
        return (simulationEndTime - simulationStartTime) / 1000.0;
    }
    
    public int getTotalSimulations() {
        return scoreFrequencies.values().stream().mapToInt(Integer::intValue).sum();
    }
    
    public SimulationStats getStatistics() {
        return new SimulationStats(scoreFrequencies, getTotalSimulations());
    }
    
    public static class SimulationStats {
        private final int totalGames;
        private final int minScore;
        private final int maxScore;
        private final int mostCommonScore;
        private final int mostCommonCount;
        private final double averageScore;
        private final double zeroProbability;
        
        public SimulationStats(Map<Integer, Integer> frequencies, int totalGames) {
            this.totalGames = totalGames;
            
            if (frequencies.isEmpty()) {
                this.minScore = this.maxScore = this.mostCommonScore = 0;
                this.mostCommonCount = 0;
                this.averageScore = 0.0;
                this.zeroProbability = 0.0;
                return;
            }
            
            this.minScore = Collections.min(frequencies.keySet());
            this.maxScore = Collections.max(frequencies.keySet());
            
            Map.Entry<Integer, Integer> mostCommon = frequencies.entrySet().stream()
                    .max(Map.Entry.comparingByValue())
                    .orElse(Map.entry(0, 0));
            this.mostCommonScore = mostCommon.getKey();
            this.mostCommonCount = mostCommon.getValue();
            
            this.averageScore = frequencies.entrySet().stream()
                    .mapToDouble(entry -> entry.getKey() * entry.getValue())
                    .sum() / totalGames;
            
            this.zeroProbability = (double) frequencies.getOrDefault(0, 0) / totalGames;
        }
        
        public int getTotalGames() { return totalGames; }
        public int getMinScore() { return minScore; }
        public int getMaxScore() { return maxScore; }
        public int getMostCommonScore() { return mostCommonScore; }
        public int getMostCommonCount() { return mostCommonCount; }
        public double getAverageScore() { return averageScore; }
        public double getZeroProbability() { return zeroProbability; }
    }
}
