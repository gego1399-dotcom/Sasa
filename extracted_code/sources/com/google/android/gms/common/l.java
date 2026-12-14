package com.google.android.gms.common;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class l extends k {

    /* renamed from: r, reason: collision with root package name */
    public final byte[] f29123r;

    public l(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f29123r = bArr;
    }

    @Override // com.google.android.gms.common.k
    public final byte[] G0() {
        return this.f29123r;
    }
}
