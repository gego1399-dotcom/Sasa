package com.google.android.gms.internal.measurement;

import I.AbstractC0461d;
import q1.C4631c;
import y.C5268k;

/* loaded from: classes3.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public int f29856a;

    /* renamed from: b, reason: collision with root package name */
    public long f29857b;

    /* renamed from: c, reason: collision with root package name */
    public Object f29858c;

    /* renamed from: d, reason: collision with root package name */
    public int f29859d;

    public P(C2155e0 c2155e0) {
        c2155e0.getClass();
    }

    public static /* synthetic */ String c(int i10, int i11, byte b7, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + b7 + String.valueOf(i10).length());
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(i10);
        return sb2.toString();
    }

    public static /* synthetic */ String d(int i10, int i11, byte b7, String str, String str2) {
        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + b7 + String.valueOf(i10).length());
        sb2.append(str);
        sb2.append(i11);
        sb2.append(str2);
        sb2.append(i10);
        return sb2.toString();
    }

    public AbstractC0461d a(I.C c2, boolean z5, int i10, int i11, int i12, int i13) {
        if (!c2.f6713b) {
            return null;
        }
        ((I.J) this.f29858c).getClass();
        I.H h6 = I.H.f6731a;
        return null;
    }

    public I.C b(boolean z5, int i10, long j10, C5268k c5268k, int i11, int i12, int i13, boolean z6, boolean z10) {
        int i14 = this.f29856a;
        int i15 = this.f29859d;
        long j11 = this.f29857b;
        I.J j12 = (I.J) this.f29858c;
        int i16 = i12 + i13;
        if (c5268k == null) {
            return new I.C(true, true);
        }
        long j13 = c5268k.f57930a;
        j12.getClass();
        I.H h6 = I.H.f6731a;
        I.H h10 = I.H.f6731a;
        if (i11 >= Integer.MAX_VALUE || ((int) (j10 & 4294967295L)) - ((int) (j13 & 4294967295L)) < 0) {
            return new I.C(true, true);
        }
        if (i10 != 0 && (i10 >= Integer.MAX_VALUE || ((int) (j10 >> 32)) - ((int) (j13 >> 32)) < 0)) {
            return z6 ? new I.C(true, true) : new I.C(true, b(z5, 0, C5268k.a(C4631c.h(j11), (((int) (j10 & 4294967295L)) - i15) - i13), new C5268k(C5268k.a(((int) (j13 >> 32)) - i14, (int) (j13 & 4294967295L))), i11 + 1, i16, 0, true, false).f6713b);
        }
        Math.max(i13, (int) (j13 & 4294967295L));
        return new I.C(false, false);
    }

    public P(I.J j10, long j11, int i10, int i11) {
        this.f29858c = j10;
        this.f29857b = j11;
        this.f29856a = i10;
        this.f29859d = i11;
    }
}
