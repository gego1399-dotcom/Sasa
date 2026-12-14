package com.incognia.internal;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ieJ implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final ArrayList f37419W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37420b;

    public ieJ(String str, ArrayList arrayList) {
        this.f37420b = str;
        this.f37419W = arrayList;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37420b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35479k = this.f37419W;
    }
}
