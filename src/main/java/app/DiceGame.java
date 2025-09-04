package app;

import java.util.*;

public class DiceGame implements DiceGameInterface {
    
    private final int numDice;
    private final int targetNumber;
    private final Random random;
    
    public DiceGame() {
        this(DiceGameConfig.NUM_DICE, DiceGameConfig.TARGET_NUMBER);
    }
    
    public DiceGame(int numDice, int targetNumber) {
        this.numDice = numDice;
        this.targetNumber = targetNumber;
        this.random = new Random();
    }
    
    @Override
    public int simulateSingleGame() {
        List<Integer> dice = initializeDice();
        int totalScore = 0;
        
        while (!dice.isEmpty()) {
            int roundScore = playRound(dice);
            totalScore += roundScore;
        }
        
        return totalScore;
    }
    
    private List<Integer> initializeDice() {
        List<Integer> dice = new ArrayList<>();
        for (int i = 0; i < numDice; i++) {
            dice.add(rollDie());
        }
        return dice;
    }
    
    private int playRound(List<Integer> dice) {
        boolean hasTargetNumber = dice.contains(targetNumber);
        
        if (hasTargetNumber) {
            // Remove all target numbers, score is 0
            dice.removeIf(die -> die == targetNumber);
            return 0;
        } else {
            // Remove the lowest die, score is its value
            int minValue = Collections.min(dice);
            dice.remove(Integer.valueOf(minValue));
            return minValue;
        }
    }
    
    private int rollDie() {
        return random.nextInt(DiceGameConfig.MAX_DIE_VALUE - DiceGameConfig.MIN_DIE_VALUE + 1) + DiceGameConfig.MIN_DIE_VALUE;
    }
    
    @Override
    public String getGameName() {
        return "Standard Dice Game (Target: " + targetNumber + ")";
    }
    
    @Override
    public int getNumberOfDice() {
        return numDice;
    }
    
    @Override
    public int getTargetNumber() {
        return targetNumber;
    }
    
    public String demonstrateSingleGame() {
        StringBuilder log = new StringBuilder();
        List<Integer> dice = initializeDice();
        int totalScore = 0;
        int round = 1;
        
        log.append("=== Single Game Demonstration ===\n");
        log.append("Starting with ").append(numDice).append(" dice: ").append(dice).append("\n");
        
        while (!dice.isEmpty()) {
            log.append("\nRound ").append(round).append(":\n");
            log.append("Current dice: ").append(dice).append("\n");
            
            boolean hasTargetNumber = dice.contains(targetNumber);
            
            if (hasTargetNumber) {
                int targetCount = (int) dice.stream().filter(die -> die == targetNumber).count();
                dice.removeIf(die -> die == targetNumber);
                log.append("Found ").append(targetCount).append(" ").append(targetNumber).append("(s), removing them. Score for this round: 0\n");
            } else {
                int minValue = Collections.min(dice);
                dice.remove(Integer.valueOf(minValue));
                log.append("No ").append(targetNumber).append("s found. Removing lowest die (").append(minValue).append("). Score for this round: ").append(minValue).append("\n");
                totalScore += minValue;
            }
            
            log.append("Remaining dice: ").append(dice).append("\n");
            log.append("Current total score: ").append(totalScore).append("\n");
            round++;
        }
        
        log.append("\nGame finished! Final score: ").append(totalScore).append("\n");
        return log.toString();
    }
}
