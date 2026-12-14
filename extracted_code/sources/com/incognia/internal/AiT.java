package com.incognia.internal;

/* loaded from: classes.dex */
public final class AiT implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final XOD f35162W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35163b;

    public AiT(String str, XOD xod) {
        this.f35163b = str;
        this.f35162W = xod;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f35163b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.VL = this.f35162W;
    }
}
