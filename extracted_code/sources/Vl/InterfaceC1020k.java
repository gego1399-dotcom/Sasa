package Vl;

import java.nio.channels.WritableByteChannel;

/* renamed from: Vl.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1020k extends I, WritableByteChannel {
    InterfaceC1020k C1(int i10, byte[] bArr);

    InterfaceC1020k K1(long j10);

    InterfaceC1020k M();

    InterfaceC1020k O1(int i10, int i11, String str);

    InterfaceC1020k Q0(long j10);

    long S(K k10);

    InterfaceC1020k Z1(C1022m c1022m);

    @Override // Vl.I, java.io.Flushable
    void flush();

    InterfaceC1020k m0(String str);

    InterfaceC1020k write(byte[] bArr);

    InterfaceC1020k writeByte(int i10);

    InterfaceC1020k writeInt(int i10);

    InterfaceC1020k writeShort(int i10);

    C1019j y();
}
