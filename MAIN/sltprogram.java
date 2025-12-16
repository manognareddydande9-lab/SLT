package SLT.MAIN;

import java.util.*;

interface MatchOperations {
    void updateMatch(int goalsFor, int goalsAgainst);
}

abstract class TeamBase {
    protected String name;
    protected int matchesPlayed, wins, draws, losses, points;

    TeamBase(String name) {
        this.name = name;
    }

    abstract void display();
}

class InvalidTeamException extends Exception {
    InvalidTeamException(String msg) {
        super(msg);
    }
}
class Team extends TeamBase implements MatchOperations {

    Team(String name) {
        super(name);
    }

    @Override
    public void updateMatch(int goalsFor, int goalsAgainst) {
        matchesPlayed++;

        if (goalsFor > goalsAgainst) {
            wins++;
            points += 3;
        } else if (goalsFor == goalsAgainst) {
            draws++;
            points += 1;
        } else {
            losses++;
        }
    }

    public void updateMatch() {
        matchesPlayed++;
    }

    @Override
	public
    void display() {
        System.out.println(name+"\t " +matchesPlayed+"\t "+wins+ "\t"+draws +"\t "+losses+"\t"+points);
    }
}

public class sltprogram {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of teams: ");
            int n = sc.nextInt();
            sc.nextLine();

            Map<Integer, Team> teams = new HashMap<>();

            for (int i = 0; i < n; i++) {
                System.out.print("Enter team name: ");
                teams.put(i, new Team(sc.nextLine()));
            }

            System.out.print("Enter number of matches: ");
            int matches = sc.nextInt();

            for (int i = 0; i < matches; i++) {
                System.out.println("\nMatch " + (i + 1));

                System.out.print("Enter Team 1 index: ");
                int t1 = sc.nextInt();

                System.out.print("Enter goals scored by Team 1: ");
                int g1 = sc.nextInt();

                System.out.print("Enter Team 2 index: ");
                int t2 = sc.nextInt();

                System.out.print("Enter goals scored by Team 2: ");
                int g2 = sc.nextInt();

                if (!teams.containsKey(t1) || !teams.containsKey(t2)) {
                    throw new InvalidTeamException("Invalid team index entered!");
                }

                teams.get(t1).updateMatch(g1, g2);
                teams.get(t2).updateMatch(g2, g1);
            }

            System.out.println("\n===== FINAL LEAGUE TABLE =====");
            System.out.println("Team\tMP\tW\tD\tL\tPts");

            for (Team t : teams.values()) {
                t.display();
            }

        } catch (InvalidTeamException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input!");
        } finally {
            sc.close();
        }
    }
}