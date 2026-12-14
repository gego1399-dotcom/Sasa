package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes3.dex */
public final class K3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29779e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f29780f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L3 f29781g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K3(L3 l32, Activity activity, int i10) {
        super(l32.f29812a, true);
        this.f29779e = i10;
        switch (i10) {
            case 1:
                this.f29780f = activity;
                this.f29781g = l32;
                super(l32.f29812a, true);
                break;
            default:
                this.f29780f = activity;
                this.f29781g = l32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f29779e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29781g.f29812a.f29830h)).onActivityStoppedByScionActivityInfo(zzdd.f(this.f29780f), this.f29683b);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29781g.f29812a.f29830h)).onActivityDestroyedByScionActivityInfo(zzdd.f(this.f29780f), this.f29683b);
                break;
        }
    }
}
