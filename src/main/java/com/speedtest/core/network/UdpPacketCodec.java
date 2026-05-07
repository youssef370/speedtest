package com.speedtest.core.network;

import java.nio.ByteBuffer;

public class UdpPacketCodec {

  private static final int PACKET_SIZE = Integer.BYTES + Long.BYTES;

  public static byte[] encode(UdpPacket packet) {
    ByteBuffer buf = ByteBuffer.allocate(PACKET_SIZE);

    buf.putInt(packet.getSequenceId());
    buf.putLong(packet.getTimestamp());

    return buf.array();
  }

  public static UdpPacket decode(byte[] data) {
    if (data == null || data.length < PACKET_SIZE) {
      throw new IllegalArgumentException("Invalid UDP packet size");
    }

    ByteBuffer buf = ByteBuffer.wrap(data);

    int sequenceId = buf.getInt();
    long timestamp = buf.getLong();

    return new UdpPacket(sequenceId, timestamp);
  }
}
