package com.speedtest.probes;

import java.util.List;

public class PingStats {
  // METADATA
  private final long timestamp;
  private final String serverHost;

  // COUNTS
  private final int totalSent;
  private final int totalReceived;

  // LATENCY
  private final long minRtt;
  private final long maxRtt;
  private final double avgRtt;

  // JITTER
  private final double jitter;

  // HISTORY
  private final List<Long> rttHistory;
  private final List<Double> jitterHistory;

  public PingStats(long timestamp, String serverHost, int totalSent,
                   int totalReceived, long minRtt, long maxRtt, double avgRtt,
                   double jitter, List<Long> rttHistory,
                   List<Double> jitterHistory) {
    this.timestamp = timestamp;
    this.serverHost = serverHost;
    this.totalSent = totalSent;
    this.totalReceived = totalReceived;
    this.minRtt = minRtt;
    this.maxRtt = maxRtt;
    this.avgRtt = avgRtt;
    this.jitter = jitter;
    this.rttHistory = rttHistory;
    this.jitterHistory = jitterHistory;
  }

  public long getTimestamp() { return timestamp; }

  public String getServerHost() { return serverHost; }

  public int getTotalSent() { return totalSent; }

  public int getTotalReceived() { return totalReceived; }

  public double getPacketLoss() {
    if (this.totalSent == 0)
      return 0;
    return (double)(this.totalSent - this.totalReceived) / this.totalSent;
  }

  public long getMinRtt() { return minRtt; }

  public long getMaxRtt() { return maxRtt; }

  public double getAvgRtt() { return avgRtt; }

  public double getJitter() { return jitter; }

  public List<Long> getRttHistory() { return rttHistory; }

  public List<Double> getJitterHistory() { return jitterHistory; }
}
