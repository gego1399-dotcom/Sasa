package com.incognia.internal;

/* loaded from: classes.dex */
public final class ktj implements G1 {

    /* renamed from: W, reason: collision with root package name */
    public final gh f37575W;

    /* renamed from: b, reason: collision with root package name */
    public final String f37576b;

    public ktj(String str, gh ghVar) {
        this.f37576b = str;
        this.f37575W = ghVar;
    }

    @Override // com.incognia.internal.G1
    public final String b() {
        return this.f37576b;
    }

    @Override // com.incognia.internal.G1
    public final void b(FM4 fm4) {
        fm4.vZZ = this.f37575W;
    }
}
