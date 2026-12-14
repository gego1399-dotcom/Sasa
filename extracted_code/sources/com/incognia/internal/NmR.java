package com.incognia.internal;

import java.util.List;

/* loaded from: classes.dex */
public final class NmR implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final List f36043W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36044b;

    public NmR(String str, List list) {
        this.f36044b = str;
        this.f36043W = list;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36044b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.sA = this.f36043W;
    }
}
