package Ub;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* loaded from: classes3.dex */
public final class d implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f16188a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Bundle f16189b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f16190c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DeferredLifecycleHelper f16191d;

    public d(DeferredLifecycleHelper deferredLifecycleHelper, Activity activity, Bundle bundle, Bundle bundle2) {
        this.f16188a = activity;
        this.f16189b = bundle;
        this.f16190c = bundle2;
        this.f16191d = deferredLifecycleHelper;
    }

    @Override // Ub.i
    public final int a() {
        return 0;
    }

    @Override // Ub.i
    public final void b() {
        this.f16191d.f29299a.onInflate(this.f16188a, this.f16189b, this.f16190c);
    }
}
