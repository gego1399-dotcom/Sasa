package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.s3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2297s3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30414e = 1;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ M3 f30415f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f30416g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297s3(M3 m32, I3 i32) {
        super(m32, true);
        this.f30416g = i32;
        Objects.requireNonNull(m32);
        this.f30415f = m32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30414e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30415f.f29830h)).setUserId((String) this.f30416g, this.f29682a);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30415f.f29830h)).registerOnMeasurementEventListener((I3) this.f30416g);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2297s3(M3 m32, String str) {
        super(m32, true);
        this.f30416g = str;
        Objects.requireNonNull(m32);
        this.f30415f = m32;
    }
}
