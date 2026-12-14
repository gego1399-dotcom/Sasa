package com.incognia.internal;

/* loaded from: classes.dex */
public final class DfE implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final p8 f35341W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35342b;

    public DfE(String str, p8 p8Var) {
        this.f35342b = str;
        this.f35341W = p8Var;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35342b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35453C = this.f35341W;
    }
}
