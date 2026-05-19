package minesweeper;

public record MatchSummary (int matchId, String botType, String result, long timeMs, int totalClicks)
implements Comparable <MatchSummary> {
	
	public MatchSummary{
		if (timeMs < 0) {
			throw new IllegalArgumentException ("Time cannot be negative");
		}
		
		if (totalClicks < 0) {
			throw new IllegalArgumentException ("The total number of clicks cannot be negative");
		}
	}
	
	@Override
	public int compareTo(MatchSummary m) {

	    int res = Long.compare(this.timeMs(), m.timeMs());

	    if (res == 0) {
	        res = Integer.compare(this.totalClicks(), m.totalClicks());
	    }

	    if (res == 0) {
	        res = Integer.compare(this.matchId(), m.matchId());
	    }

	    return res;
	}
	
}
