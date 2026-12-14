package com.google.android.gms.internal.measurement;

import java.nio.ByteBuffer;

/* renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2324v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f30464a;

    static {
        byte[] bArr = new byte[0];
        f30464a = bArr;
        ByteBuffer.wrap(bArr);
        int i10 = 0 + 0;
        try {
            if (i10 < 0) {
                throw new C2364z0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
            if (i10 > Integer.MAX_VALUE) {
                throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
        } catch (C2364z0 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int a(byte[] bArr, int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }
}
