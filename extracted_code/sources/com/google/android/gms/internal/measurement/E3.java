package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class E3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f29645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M3 f29646f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E3(M3 m32, boolean z5) {
        super(m32, true);
        this.f29645e = z5;
        this.f29646f = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29646f.f29830h)).setDataCollectionEnabled(this.f29645e);
    }
}
