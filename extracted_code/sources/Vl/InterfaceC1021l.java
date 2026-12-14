package Vl;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* renamed from: Vl.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1021l extends K, ReadableByteChannel {
    String D0();

    boolean H0(long j10, C1022m c1022m);

    String H1(Charset charset);

    C1022m X0(long j10);

    void Y0(C1019j c1019j, long j10);

    String a0(long j10);

    long i2(C1022m c1022m);

    int k2(z zVar);

    void n(long j10);

    long n2();

    E peek();

    InputStream q2();

    byte readByte();

    void readFully(byte[] bArr);

    int readInt();

    long readLong();

    short readShort();

    boolean request(long j10);

    void skip(long j10);

    long u1(C1022m c1022m);

    C1019j y();

    long y1(InterfaceC1020k interfaceC1020k);
}
