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

  public long getRtt() { return this.rtt; }

  public boolean getSuccess() { return this.success; }

  public int getSequenceId() { return this.sequenceId; }
}
