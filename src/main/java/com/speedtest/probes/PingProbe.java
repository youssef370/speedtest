package com.speedtest.probes;

import com.speedtest.core.network.UdpClient;
import com.speedtest.core.network.UdpPacket;
import com.speedtest.core.network.UdpPacketCodec;
import java.io.IOException;
import java.util.ArrayDeque;

public class PingProbe {
  private int sequenceId;
  private UdpClient client;
  private Long previousRtt;
  private final int JITTER_WINDOWSIZE = 15;
  private final ArrayDeque<Long> jitterWindow = new ArrayDeque<>();

  public PingProbe(UdpClient client) {
    this.sequenceId = 0;
    this.previousRtt = null;
    this.client = client;
  }

  public PingResult pingOnce() {
    this.sequenceId++;
    long timestamp = System.nanoTime();
    UdpPacket packet = new UdpPacket(sequenceId, timestamp);
    byte[] encodedPacket = UdpPacketCodec.encode(packet);

    long t1 = System.nanoTime();

    try {
      byte[] response = client.sendAndReceive(encodedPacket);
      long t2 = System.nanoTime();

      UdpPacket decodedResponse = UdpPacketCodec.decode(response);
      if (decodedResponse.getSequenceId() != packet.getSequenceId()) {
        return new PingResult(sequenceId, 0, false);
      }
      long rtt = computeRtt(t1, t2);

      updateJitter(rtt);
      return new PingResult(sequenceId, rtt, true);
    } catch (IOException e) {
      e.printStackTrace();
      return new PingResult(sequenceId, 0, false);
    }
  }

  public long computeRtt(long start, long end) { return end - start; }

  public void updateJitter(long rtt) {
    if (this.previousRtt != null) {
      long diff = Math.abs(rtt - this.previousRtt);

      this.jitterWindow.addLast(diff);

      if (this.jitterWindow.size() > this.JITTER_WINDOWSIZE) {
        this.jitterWindow.removeFirst();
      }
    }

    this.previousRtt = rtt;
  }

  public double getJitter() {
    if (this.jitterWindow.isEmpty())
      return 0;

    long sum = 0;
    for (long diff : this.jitterWindow) {
      sum += diff;
    }

    return (double)sum / this.jitterWindow.size();
  }
}
