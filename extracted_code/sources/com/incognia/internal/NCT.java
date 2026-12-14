package com.incognia.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class NCT implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f35978W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35979b;

    public NCT(String str, ArrayList arrayList) {
        this.f35979b = str;
        this.f35978W = arrayList;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35979b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35455G = this.f35978W;
    }
}
