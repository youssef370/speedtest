package com.speedtest.probes;

public class PingResult {
  private final int sequenceId;
  private final long rtt;
  private final boolean success;

  public PingResult(int sequenceId, long rtt, boolean success) {
    this.sequenceId = sequenceId;
    this.rtt = rtt;
    this.success = success;
  }
}
