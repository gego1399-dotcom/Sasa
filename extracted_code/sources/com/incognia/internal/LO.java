package com.incognia.internal;

import java.util.List;

/* loaded from: classes4.dex */
public final class LO implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final List f35841W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35842b;

    public LO(String str, List list) {
        this.f35842b = str;
        this.f35841W = list;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35842b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35475d = this.f35841W;
    }
}
