package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class D3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BinderC2118a3 f29623e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f29624f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ M3 f29625g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public D3(M3 m32, BinderC2118a3 binderC2118a3, int i10) {
        super(m32, true);
        this.f29623e = binderC2118a3;
        this.f29624f = i10;
        this.f29625g = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29625g.f29830h)).getTestFlag(this.f29623e, this.f29624f);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void b() {
        this.f29623e.p0(null);
    }
}
