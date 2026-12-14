package com.incognia.internal;

/* loaded from: classes.dex */
public final class xqS implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final mqI f38645W;

    /* renamed from: b, reason: collision with root package name */
    public final String f38646b;

    public xqS(String str, mqI mqi) {
        this.f38646b = str;
        this.f38645W = mqi;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f38646b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.TF1 = this.f38645W;
    }
}
