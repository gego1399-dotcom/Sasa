package com.incognia.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class Ua implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f36511W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36512b;

    public Ua(String str, ArrayList arrayList) {
        this.f36512b = str;
        this.f36511W = arrayList;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36512b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.iMc = this.f36511W;
    }
}
