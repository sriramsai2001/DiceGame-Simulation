package app;

public class DiceGameConfig {
    // Game settings
    public static final int NUM_SIMULATIONS = 10000;
    public static final int NUM_DICE = 5;
    public static final int TARGET_NUMBER = 3;
    
    public static final int MIN_DIE_VALUE = 1;
    public static final int MAX_DIE_VALUE = 6;
    
    // Display options
    public static final int DECIMAL_PLACES = 2;
    public static final boolean SHOW_DETAILED_STATS = true;
    public static final boolean SHOW_SINGLE_GAME_DEMO = true;
    public static final boolean ENABLE_PERFORMANCE_LOGGING = false;
    
    public static boolean isValid() {
        return NUM_SIMULATIONS > 0 && 
               NUM_DICE > 0 && 
               TARGET_NUMBER >= MIN_DIE_VALUE && 
               TARGET_NUMBER <= MAX_DIE_VALUE &&
               MIN_DIE_VALUE < MAX_DIE_VALUE;
    }
    
    public static String getConfigSummary() {
        return String.format("Configuration: %d simulations, %d dice, target=%d, die range=%d-%d",
                           NUM_SIMULATIONS, NUM_DICE, TARGET_NUMBER, MIN_DIE_VALUE, MAX_DIE_VALUE);
    }
}
