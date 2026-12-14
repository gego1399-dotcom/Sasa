package com.incognia.internal;

import java.util.List;

/* loaded from: classes4.dex */
public final class o0 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final List f37771W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37772b;

    public o0(String str, List list) {
        this.f37772b = str;
        this.f37771W = list;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37772b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.Hz = this.f37771W;
    }
}
