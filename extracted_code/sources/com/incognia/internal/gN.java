package com.incognia.internal;

import kotlin.text.a;

/* loaded from: classes4.dex */
public final class gN {

    /* renamed from: W, reason: collision with root package name */
    public final byte[] f37264W;

    /* renamed from: b, reason: collision with root package name */
    public final int f37265b;

    public gN(int i10, byte[] bArr) {
        this.f37265b = i10;
        this.f37264W = bArr;
    }

    public final String W() {
        return new String(this.f37264W, a.f50919a).intern();
    }

    public final long b() {
        return xFC.W(this.f37264W).longValue();
    }
}
