package com.incognia.internal;

/* loaded from: classes4.dex */
public final class VhZ implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final FzF f36588W;

    /* renamed from: b, reason: collision with root package name */
    public final String f36589b;

    public VhZ(String str, FzF fzF) {
        this.f36589b = str;
        this.f36588W = fzF;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f36589b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.f35472Y = this.f36588W;
    }
}
