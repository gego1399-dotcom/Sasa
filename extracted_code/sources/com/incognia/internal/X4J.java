package com.incognia.internal;

/* loaded from: classes.dex */
public final class X4J implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final uK f36683W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36684b;

    public X4J(String str, uK uKVar) {
        this.f36684b = str;
        this.f36683W = uKVar;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35478i = this.f36683W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36684b;
    }
}
