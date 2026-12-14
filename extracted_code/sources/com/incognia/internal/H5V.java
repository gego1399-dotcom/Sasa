package com.incognia.internal;

/* loaded from: classes.dex */
public final class H5V implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final ORV f35608W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35609b;

    public H5V(String str, ORV orv) {
        this.f35609b = str;
        this.f35608W = orv;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35609b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.oRC = this.f35608W;
    }
}
