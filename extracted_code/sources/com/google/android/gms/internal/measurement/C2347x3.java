package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* renamed from: com.google.android.gms.internal.measurement.x3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2347x3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f30493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f30494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ M3 f30495g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2347x3(M3 m32, String str, int i10) {
        super(m32, true);
        this.f30493e = i10;
        switch (i10) {
            case 1:
                this.f30494f = str;
                Objects.requireNonNull(m32);
                this.f30495g = m32;
                super(m32, true);
                break;
            default:
                this.f30494f = str;
                Objects.requireNonNull(m32);
                this.f30495g = m32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f30493e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30495g.f29830h)).beginAdUnitExposure(this.f30494f, this.f29683b);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f30495g.f29830h)).endAdUnitExposure(this.f30494f, this.f29683b);
                break;
        }
    }
}
