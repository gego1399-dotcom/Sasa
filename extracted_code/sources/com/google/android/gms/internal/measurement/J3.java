package com.google.android.gms.internal.measurement;

import android.app.Activity;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class J3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29755e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f29756f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ L3 f29757g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J3(L3 l32, Activity activity, int i10) {
        super(l32.f29812a, true);
        this.f29755e = i10;
        switch (i10) {
            case 1:
                this.f29756f = activity;
                this.f29757g = l32;
                super(l32.f29812a, true);
                break;
            case 2:
                this.f29756f = activity;
                this.f29757g = l32;
                super(l32.f29812a, true);
                break;
            default:
                this.f29756f = activity;
                this.f29757g = l32;
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f29755e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29757g.f29812a.f29830h)).onActivityStartedByScionActivityInfo(zzdd.f(this.f29756f), this.f29683b);
                break;
            case 1:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29757g.f29812a.f29830h)).onActivityResumedByScionActivityInfo(zzdd.f(this.f29756f), this.f29683b);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(this.f29757g.f29812a.f29830h)).onActivityPausedByScionActivityInfo(zzdd.f(this.f29756f), this.f29683b);
                break;
        }
    }
}
