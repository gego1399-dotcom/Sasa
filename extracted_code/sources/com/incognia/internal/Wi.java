package com.incognia.internal;

/* loaded from: classes.dex */
public final class Wi implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final D f36657W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36658b;

    public Wi(String str, D d7) {
        this.f36658b = str;
        this.f36657W = d7;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.eHc = this.f36657W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36658b;
    }
}
