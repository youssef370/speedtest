package com.speedtest.core.network;

import java.io.IOException;
import java.net.*;

public class UdpClient {
  private final DatagramSocket socket;
  private final InetAddress address;
  private final int port;
  private final String host;

  public UdpClient(String host, int port) throws IOException {
    this.socket = new DatagramSocket();
    this.socket.setSoTimeout(1000);
    this.host = host;
    this.address = InetAddress.getByName(host);
    this.port = port;
  }

  public void send(byte[] data) throws IOException {
    DatagramPacket packet =
        new DatagramPacket(data, data.length, address, port);

    socket.send(packet);
  }

  public byte[] sendAndReceive(byte[] data) throws IOException {
    DatagramPacket packet =
        new DatagramPacket(data, data.length, address, port);

    socket.send(packet);

    byte[] buf = new byte[1024];
    DatagramPacket receivePacket = new DatagramPacket(buf, buf.length);

    socket.receive(receivePacket);

    byte[] response = new byte[receivePacket.getLength()];
    System.arraycopy(receivePacket.getData(), 0, response, 0,
                     receivePacket.getLength());

    return response;
  }

  public void close() { socket.close(); }

  public String getHost() { return this.host; }
}
