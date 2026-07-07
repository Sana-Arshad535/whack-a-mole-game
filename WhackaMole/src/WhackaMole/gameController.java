package WhackaMole;

public class gameController {

    // Members / Variables
    int score;
    int moleSpeed;
    int totalTime;
    int moleCount;
    int spawnDelay;
    String difficulty;

    // Constructor
    gameController() {

        score = 0;

        // Default settings
        difficulty = "Easy";
        moleSpeed = 1000;
        totalTime = 30;
    }

    // Set difficulty
    public void setLevel(String level) {

        difficulty = level;

        if (level.equals("Easy")) {

            moleSpeed = 1000;
            totalTime=30;
            spawnDelay=500; // 0.5 seconds between moles
            moleCount=1;
        }

        else if (level.equals("Medium")) {

            moleSpeed = 850;
            totalTime=25;
            spawnDelay=400; // 0.4 seconds between moles
            moleCount=2;
        }

        else if (level.equals("Hard")) {

            moleSpeed = 750;
          totalTime=20;
          spawnDelay=300; // 0.3 seconds between moles
          moleCount=3;
        }
    }

    // Increase score
    public void increaseScore() {

        score=score+10;
    }

    // Reset game
    public void resetScore() {

        score = 0;
    }

    // Get score
    public int getScore() {

        return score;
    }

    // Get mole speed
    public int getMoleSpeed() {

        return moleSpeed;
    }

    // Get game time
    public int getGameTime() {

        return totalTime;
    }
    public int getMoleCount() {
        return moleCount;
    }
    public int getSpawnDelay() {
        return spawnDelay;
    }
    // Check game over
    public boolean isGameOver(int timeLeft) {

        if (timeLeft <= 0) {

            return true;
        }

        return false;
    }
}