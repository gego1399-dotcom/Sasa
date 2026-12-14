package com.incognia.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q0e implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f37907W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37908b;

    public q0e(String str, ArrayList arrayList) {
        this.f37908b = str;
        this.f37907W = arrayList;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35457H8 = this.f37907W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37908b;
    }
}
