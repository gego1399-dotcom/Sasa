package com.google.android.recaptcha.internal;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class D extends OutputStream {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f31572f = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    public int f31575c;

    /* renamed from: e, reason: collision with root package name */
    public int f31577e;

    /* renamed from: a, reason: collision with root package name */
    public final int f31573a = 128;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f31574b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public byte[] f31576d = new byte[128];

    public final void a(int i10) {
        this.f31574b.add(new C(this.f31576d));
        int length = this.f31575c + this.f31576d.length;
        this.f31575c = length;
        this.f31576d = new byte[Math.max(this.f31573a, Math.max(i10, length >>> 1))];
        this.f31577e = 0;
    }

    public final String toString() {
        int i10;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        synchronized (this) {
            i10 = this.f31575c + this.f31577e;
        }
        return "<ByteString.Output@" + hexString + " size=" + i10 + ">";
    }

    @Override // java.io.OutputStream
    public final synchronized void write(int i10) {
        try {
            if (this.f31577e == this.f31576d.length) {
                a(1);
            }
            byte[] bArr = this.f31576d;
            int i11 = this.f31577e;
            this.f31577e = i11 + 1;
            bArr[i11] = (byte) i10;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // java.io.OutputStream
    public final synchronized void write(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f31576d;
        int length = bArr2.length;
        int i12 = this.f31577e;
        int i13 = length - i12;
        if (i11 <= i13) {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            this.f31577e += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i12, i13);
        int i14 = i11 - i13;
        a(i14);
        System.arraycopy(bArr, i10 + i13, this.f31576d, 0, i14);
        this.f31577e = i14;
    }
}
