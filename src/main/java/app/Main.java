package app;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("Enhanced Dice Game Simulation");
        System.out.println("==============================");
        
        if (!DiceGameConfig.isValid()) {
            System.err.println("Error: Invalid configuration parameters!");
            return;
        }
        
        DiceGame game = new DiceGame();
        System.out.println("Game: " + game.getGameName());
        System.out.println("Dice: " + game.getNumberOfDice());
        System.out.println("Target: " + game.getTargetNumber());
        System.out.println();
        
        SimulationEngine engine = new SimulationEngine(game);
        engine.runSimulation(DiceGameConfig.NUM_SIMULATIONS);
        
        ResultsDisplay display = new ResultsDisplay(
            engine.getResults(),
            engine.getTotalSimulations(),
            game.getNumberOfDice(),
            engine.getSimulationDuration()
        );
        
        display.displayAll();
        
        if (DiceGameConfig.SHOW_SINGLE_GAME_DEMO) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println(game.demonstrateSingleGame());
        }
        
        demonstrateExtensibility();
    }
    
    private static void demonstrateExtensibility() {
        System.out.println("\n=== Extensibility Demonstration ===");
        
        // Different number of dice
        System.out.println("\n1. Simulation with 3 dice instead of 5:");
        DiceGame threeDiceGame = new DiceGame(3, 3);
        SimulationEngine threeDiceEngine = new SimulationEngine(threeDiceGame);
        threeDiceEngine.runSimulation(1000);
        
        ResultsDisplay threeDiceDisplay = new ResultsDisplay(
            threeDiceEngine.getResults(),
            threeDiceEngine.getTotalSimulations(),
            threeDiceGame.getNumberOfDice(),
            threeDiceEngine.getSimulationDuration()
        );
        threeDiceDisplay.displayRequiredFormat();
        
        // Different target number
        System.out.println("\n2. Simulation with target number 5 instead of 3:");
        DiceGame targetFiveGame = new DiceGame(5, 5);
        SimulationEngine targetFiveEngine = new SimulationEngine(targetFiveGame);
        targetFiveEngine.runSimulation(1000);
        
        ResultsDisplay targetFiveDisplay = new ResultsDisplay(
            targetFiveEngine.getResults(),
            targetFiveEngine.getTotalSimulations(),
            targetFiveGame.getNumberOfDice(),
            targetFiveEngine.getSimulationDuration()
        );
        targetFiveDisplay.displayRequiredFormat();
        
        // Custom configuration
        System.out.println("\n3. Custom simulation (2 dice, target 4, 500 simulations):");
        DiceGame customGame = new DiceGame(2, 4);
        SimulationEngine customEngine = new SimulationEngine(customGame);
        customEngine.runSimulation(500);
        
        ResultsDisplay customDisplay = new ResultsDisplay(
            customEngine.getResults(),
            customEngine.getTotalSimulations(),
            customGame.getNumberOfDice(),
            customEngine.getSimulationDuration()
        );
        customDisplay.displayRequiredFormat();
        
        System.out.println("\n=== Extensibility Notes ===");
        System.out.println("• To change number of dice: Modify DiceGameConfig.NUM_DICE or use DiceGame(int numDice, int targetNumber)");
        System.out.println("• To change number of simulations: Modify DiceGameConfig.NUM_SIMULATIONS or pass different value to runSimulation()");
        System.out.println("• To change target number: Modify DiceGameConfig.TARGET_NUMBER or use DiceGame(int numDice, int targetNumber)");
        System.out.println("• To create new game variations: Implement DiceGameInterface");
        System.out.println("• To modify output format: Extend ResultsDisplay class");
    }
}
