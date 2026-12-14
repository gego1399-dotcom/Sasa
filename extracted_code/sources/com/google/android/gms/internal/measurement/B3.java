package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class B3 extends G3 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f29600e = 3;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f29601f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f29602g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f29603h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B3(L3 l32, Activity activity, BinderC2118a3 binderC2118a3) {
        super(l32.f29812a, true);
        this.f29602g = activity;
        this.f29603h = binderC2118a3;
        this.f29601f = l32;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void a() {
        switch (this.f29600e) {
            case 0:
                ((InterfaceC2148d3) Preconditions.checkNotNull(((M3) this.f29601f).f29830h)).logHealthData(5, (String) this.f29602g, ObjectWrapper.wrap(this.f29603h), ObjectWrapper.wrap(null), ObjectWrapper.wrap(null));
                break;
            case 1:
                ((InterfaceC2148d3) Preconditions.checkNotNull(((M3) this.f29601f).f29830h)).performAction((Bundle) this.f29602g, (BinderC2118a3) this.f29603h, this.f29682a);
                break;
            case 2:
                ((InterfaceC2148d3) Preconditions.checkNotNull(((M3) this.f29601f).f29830h)).getMaxUserProperties((String) this.f29602g, (BinderC2118a3) this.f29603h);
                break;
            default:
                ((InterfaceC2148d3) Preconditions.checkNotNull(((L3) this.f29601f).f29812a.f29830h)).onActivitySaveInstanceStateByScionActivityInfo(zzdd.f((Activity) this.f29602g), (BinderC2118a3) this.f29603h, this.f29683b);
                break;
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public void b() {
        switch (this.f29600e) {
            case 1:
                ((BinderC2118a3) this.f29603h).p0(null);
                break;
            case 2:
                ((BinderC2118a3) this.f29603h).p0(null);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B3(M3 m32, Bundle bundle, BinderC2118a3 binderC2118a3) {
        super(m32, true);
        this.f29602g = bundle;
        this.f29603h = binderC2118a3;
        Objects.requireNonNull(m32);
        this.f29601f = m32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B3(M3 m32, String str, BinderC2118a3 binderC2118a3) {
        super(m32, true);
        this.f29602g = str;
        this.f29603h = binderC2118a3;
        Objects.requireNonNull(m32);
        this.f29601f = m32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B3(M3 m32, String str, Object obj) {
        super(m32, false);
        this.f29602g = str;
        this.f29603h = obj;
        this.f29601f = m32;
    }
}
