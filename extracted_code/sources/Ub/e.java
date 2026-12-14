package Ub;

import android.os.Bundle;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* loaded from: classes3.dex */
public final class e implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Bundle f16192a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeferredLifecycleHelper f16193b;

    public e(DeferredLifecycleHelper deferredLifecycleHelper, Bundle bundle) {
        this.f16192a = bundle;
        this.f16193b = deferredLifecycleHelper;
    }

    @Override // Ub.i
    public final int a() {
        return 1;
    }

    @Override // Ub.i
    public final void b() {
        this.f16193b.f29299a.onCreate(this.f16192a);
    }
}
