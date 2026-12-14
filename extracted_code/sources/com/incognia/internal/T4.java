package com.incognia.internal;

/* loaded from: classes4.dex */
public final class T4 implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final ao f36432W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36433b;

    public T4(String str, ao aoVar) {
        this.f36433b = str;
        this.f36432W = aoVar;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36433b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35481n9 = this.f36432W;
    }
}
