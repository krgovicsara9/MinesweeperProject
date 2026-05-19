package minesweeper;

public class TestMatchesAnalysis {

	 public static void main(String[] args) {

	        MatchDataset dataset = MatchSummaryFactory.readMatches("matches.csv");

	        System.out.println("===== MATCHES ANALYSIS REPORT =====");

	        System.out.println("Average clicks in VICTORY matches: "
	                + dataset.getAverageClicksByResult("VICTORY"));

	        System.out.println("Average clicks in DEFEAT matches: "
	                + dataset.getAverageClicksByResult("DEFEAT"));

	        System.out.println("Match with highest click rate: "
	                + dataset.getMatchWithHighestClickRate());

	        System.out.println("===================================");
	    }
	 
}
