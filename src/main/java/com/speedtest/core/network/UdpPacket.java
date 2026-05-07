package com.speedtest.core.network;

public class UdpPacket {
  private final int sequenceId;
  private final long timestamp;

  public UdpPacket(int id, long timestamp) {
    this.sequenceId = id;
    this.timestamp = timestamp;
  }

  public int getSequenceId() { return sequenceId; }

  public long getTimestamp() { return timestamp; }
}
