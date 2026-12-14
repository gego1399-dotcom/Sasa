package com.google.android.gms.internal.measurement;

/* loaded from: classes3.dex */
public final class S extends T {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f29952c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29953d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29954e;

    public S(int i10, int i11, byte[] bArr) {
        V.B(i10, i10 + i11, bArr.length);
        this.f29952c = bArr;
        this.f29953d = i10;
        this.f29954e = i11;
    }

    public final /* synthetic */ byte[] E() {
        return this.f29952c;
    }

    public final /* synthetic */ int F() {
        return this.f29953d;
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final byte f(int i10) {
        return this.f29952c[this.f29953d + i10];
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final int n() {
        return this.f29954e;
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final T r(int i10, int i11) {
        int B10 = V.B(i10, i11, this.f29954e);
        return B10 == 0 ? V.f30011b : new S(this.f29953d + i10, B10, this.f29952c);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final void s(int i10, byte[] bArr) {
        System.arraycopy(this.f29952c, this.f29953d, bArr, 0, i10);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final void t(AbstractC2135c0 abstractC2135c0) {
        abstractC2135c0.m0(this.f29953d, this.f29954e, this.f29952c);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final boolean w(V v10) {
        boolean z5 = v10 instanceof U;
        if (!z5 && !(v10 instanceof S)) {
            return v10.w(this);
        }
        int n = v10.n();
        int i10 = this.f29954e;
        if (i10 > n) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 18 + String.valueOf(i10).length());
            sb2.append("Length too large: ");
            sb2.append(i10);
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 > v10.n()) {
            int n3 = v10.n();
            StringBuilder sb3 = new StringBuilder(String.valueOf(i10).length() + 27 + String.valueOf(n3).length());
            sb3.append("Ran off end of other: 0, ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(n3);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f29952c;
        int i11 = this.f29953d;
        if (z5) {
            return V.D(i11, 0, i10, bArr, ((U) v10).f29988c);
        }
        if (!(v10 instanceof S)) {
            return v10.r(0, i10).equals(r(i11, i10 + i11));
        }
        S s6 = (S) v10;
        return V.D(i11, s6.f29953d, i10, bArr, s6.f29952c);
    }

    @Override // com.google.android.gms.internal.measurement.V
    public final int x(int i10, int i11) {
        return AbstractC2324v0.a(this.f29952c, i10, this.f29953d, i11);
    }
}
