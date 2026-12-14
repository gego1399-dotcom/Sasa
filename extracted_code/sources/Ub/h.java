package Ub;

import com.google.android.gms.dynamic.DeferredLifecycleHelper;

/* loaded from: classes3.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16201a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeferredLifecycleHelper f16202b;

    public /* synthetic */ h(DeferredLifecycleHelper deferredLifecycleHelper, int i10) {
        this.f16201a = i10;
        this.f16202b = deferredLifecycleHelper;
    }

    @Override // Ub.i
    public final int a() {
        switch (this.f16201a) {
            case 0:
                return 4;
            default:
                return 5;
        }
    }

    @Override // Ub.i
    public final void b() {
        switch (this.f16201a) {
            case 0:
                this.f16202b.f29299a.onStart();
                break;
            default:
                this.f16202b.f29299a.onResume();
                break;
        }
    }
}
