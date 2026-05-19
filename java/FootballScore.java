import java.util.Arrays;

public class FootballScore {
    static void main() {
        String[] scoreArray = createScores(38);
        System.out.println(Arrays.toString(scoreArray));
        System.out.println("Points: " + calculateTeamPoints(scoreArray));
    }

    public static String[] createScores(int noOfGames) {
        String[] scores = new String[noOfGames];
        for (int i = 0; i < noOfGames; i++) {
            int Xscore = (int) (Math.random() * 5);
            int Yscore = (int) (Math.random() * 5);
            String score = String.valueOf(Xscore) + ":" + String.valueOf(Yscore);
            scores[i] = score;
        }
        return scores;
    }

    public static int calculateTeamPoints(String[] scores) {
        int teamPoints = 0;
        for (int i = 0; i < scores.length; i++) {
            int Xscore = Integer.parseInt(String.valueOf(scores[i].charAt(0)));
            int Yscore = Integer.parseInt(String.valueOf(scores[i].charAt(2)));
            if (Xscore > Yscore) {
                teamPoints += 3;
            } else if (Xscore == Yscore) {
                teamPoints += 1;
            }
        }
        return teamPoints;
    }
}