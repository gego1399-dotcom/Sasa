package com.incognia.internal;

/* loaded from: classes.dex */
public final class VHb implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final Mh f36559W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36560b;

    public VHb(String str, Mh mh2) {
        this.f36560b = str;
        this.f36559W = mh2;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.PqK = this.f36559W;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36560b;
    }
}
