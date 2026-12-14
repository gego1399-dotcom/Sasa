package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.q3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2278q3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bundle f30376f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ M3 f30377g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2278q3(M3 m32, Bundle bundle, int i10) {
        super(m32, true);
        this.f30375e = i10;
        switch (i10) {
            case 1:
                this.f30376f = bundle;
                Objects.requireNonNull(m32);
                this.f30377g = m32;
                super(m32, true);
                break;
            case 2:
                this.f30376f = bundle;
                Objects.requireNonNull(m32);
                this.f30377g = m32;
                super(m32, true);
                break;
            default:
                this.f30376f = bundle;
                Objects.requireNonNull(m32);
                this.f30377g = m32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30375e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30377g.f29830h)).setConditionalUserProperty(this.f30376f, this.f29682a);
                break;
            case 1:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30377g.f29830h)).setConsentThirdParty(this.f30376f, this.f29682a);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30377g.f29830h)).setDefaultEventParameters(this.f30376f);
                break;
        }
    }
}
