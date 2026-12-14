package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class U extends T {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f29988c;

    public U(byte[] bArr) {
        bArr.getClass();
        this.f29988c = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final byte f(int i10) {
        return this.f29988c[i10];
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final int n() {
        return this.f29988c.length;
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final T r(int i10, int i11) {
        byte[] bArr = this.f29988c;
        int B10 = V.B(0, i11, bArr.length);
        return B10 == 0 ? V.f30011b : new S(0, B10, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final void s(int i10, byte[] bArr) {
        System.arraycopy(this.f29988c, 0, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final void t(AbstractC2135c0 abstractC2135c0) {
        byte[] bArr = this.f29988c;
        abstractC2135c0.m0(0, bArr.length, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final boolean w(V v10) {
        boolean z5 = v10 instanceof U;
        byte[] bArr = this.f29988c;
        if (z5) {
            return Arrays.equals(bArr, ((U) v10).f29988c);
        }
        boolean z6 = v10 instanceof S;
        if (!z6) {
            return v10.w(this);
        }
        int n = v10.n();
        int length = bArr.length;
        if (length > n) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb2.append("Length too large: ");
            sb2.append(length);
            sb2.append(length);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (length <= v10.n()) {
            if (z5) {
                return V.D(0, 0, length, bArr, ((U) v10).f29988c);
            }
            if (!z6) {
                return v10.r(0, length).equals(r(0, length));
            }
            S s6 = (S) v10;
            return V.D(0, s6.F(), length, bArr, s6.E());
        }
        int n3 = v10.n();
        StringBuilder sb3 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(n3).length());
        sb3.append("Ran off end of other: 0, ");
        sb3.append(length);
        sb3.append(", ");
        sb3.append(n3);
        throw new IllegalArgumentException(sb3.toString());
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final int x(int i10, int i11) {
        return AbstractC2324v0.a(this.f29988c, i10, 0, i11);
    }
}
