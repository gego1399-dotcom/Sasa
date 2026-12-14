package Ub;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* loaded from: classes3.dex */
public final class f implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f16194a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LayoutInflater f16195b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f16196c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f16197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DeferredLifecycleHelper f16198e;

    public f(DeferredLifecycleHelper deferredLifecycleHelper, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f16194a = frameLayout;
        this.f16195b = layoutInflater;
        this.f16196c = viewGroup;
        this.f16197d = bundle;
        this.f16198e = deferredLifecycleHelper;
    }

    @Override // Ub.i
    public final int a() {
        return 2;
    }

    @Override // Ub.i
    public final void b() {
        FrameLayout frameLayout = this.f16194a;
        frameLayout.removeAllViews();
        frameLayout.addView(this.f16198e.f29299a.onCreateView(this.f16195b, this.f16196c, this.f16197d));
    }
}
