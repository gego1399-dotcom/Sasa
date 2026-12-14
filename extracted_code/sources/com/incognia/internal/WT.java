package com.incognia.internal;

/* loaded from: classes4.dex */
public final class WT implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final jW f36649W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36650b;

    public WT(String str, jW jWVar) {
        this.f36650b = str;
        this.f36649W = jWVar;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36650b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35484s0 = this.f36649W;
    }
}
