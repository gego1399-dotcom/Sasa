package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.v3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2327v3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f30468e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M3 f30469f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2327v3(M3 m32, long j10) {
        super(m32, true);
        this.f30468e = j10;
        Objects.requireNonNull(m32);
        this.f30469f = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30469f.f29830h)).setSessionTimeoutDuration(this.f30468e);
    }
}
