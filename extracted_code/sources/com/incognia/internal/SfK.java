package com.incognia.internal;

/* loaded from: classes.dex */
public final class SfK implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final OME f36408W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36409b;

    public SfK(String str, OME ome) {
        this.f36409b = str;
        this.f36408W = ome;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.ar = this.f36408W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36409b;
    }
}
