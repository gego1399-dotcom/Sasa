package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import dc.RunnableC2926o0;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2307t3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30428e = 2;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M3 f30429f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f30430g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307t3(M3 m32, H3 h32) {
        super(m32, true);
        this.f30430g = h32;
        Objects.requireNonNull(m32);
        this.f30429f = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30428e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30429f.f29830h)).setMeasurementEnabled(((Boolean) this.f30430g).booleanValue(), this.f29682a);
                break;
            case 1:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30429f.f29830h)).retrieveAndUploadBatches(new BinderC2357y3(this, (RunnableC2926o0) this.f30430g));
                break;
            case 2:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30429f.f29830h)).setEventInterceptor((H3) this.f30430g);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30429f.f29830h)).unregisterOnMeasurementEventListener((I3) this.f30430g);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307t3(M3 m32, I3 i32) {
        super(m32, true);
        this.f30430g = i32;
        Objects.requireNonNull(m32);
        this.f30429f = m32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307t3(M3 m32, RunnableC2926o0 runnableC2926o0) {
        super(m32, true);
        this.f30430g = runnableC2926o0;
        this.f30429f = m32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2307t3(M3 m32, Boolean bool) {
        super(m32, true);
        this.f30430g = bool;
        Objects.requireNonNull(m32);
        this.f30429f = m32;
    }
}
