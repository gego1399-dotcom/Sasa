package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.u3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2317u3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ M3 f30445e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2317u3(M3 m32) {
        super(m32, true);
        Objects.requireNonNull(m32);
        this.f30445e = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        M3 m32 = this.f30445e;
        if (m32.f29831i >= 170) {
            ((InterfaceC2148d3) Preconditions.checkNotNull(m32.f29830h)).resetAnalyticsDataWithElapsedTime(this.f29682a, this.f29683b);
        } else {
            ((InterfaceC2148d3) Preconditions.checkNotNull(m32.f29830h)).resetAnalyticsData(this.f29682a);
        }
    }
}
