package com.incognia.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class kIx implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final List f37540W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37541b;

    public kIx(String str, List list) {
        this.f37541b = str;
        this.f37540W = list;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37541b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.lCi = this.f37540W;
    }
}
