package com.google.android.gms.internal.auth;

/* loaded from: classes3.dex */
public final class Q extends T {

    /* renamed from: d, reason: collision with root package name */
    public final int f29379d;

    public Q(int i10, byte[] bArr) {
        super(bArr);
        T.s(0, i10, bArr.length);
        this.f29379d = i10;
    }

    @Override // com.google.android.gms.internal.auth.T
    public final byte f(int i10) {
        int i11 = this.f29379d;
        if (((i11 - (i10 + 1)) | i10) >= 0) {
            return this.f29387b[i10];
        }
        if (i10 < 0) {
            throw new ArrayIndexOutOfBoundsException(j0.f.f(i10, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(j0.f.g(i10, "Index > length: ", i11, ", "));
    }

    @Override // com.google.android.gms.internal.auth.T
    public final byte n(int i10) {
        return this.f29387b[i10];
    }

    @Override // com.google.android.gms.internal.auth.T
    public final int r() {
        return this.f29379d;
    }
}
