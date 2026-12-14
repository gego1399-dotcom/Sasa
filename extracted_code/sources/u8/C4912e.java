package u8;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1349x;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: u8.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4912e implements DefaultLifecycleObserver {

    /* renamed from: a, reason: collision with root package name */
    public boolean f55408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A8.a f55409b;

    public C4912e(A8.a aVar) {
        this.f55409b = aVar;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(InterfaceC1349x owner) {
        Intrinsics.d(owner, "owner");
        if (this.f55408a) {
            this.f55408a = false;
            ((fl.i) this.f55409b.f694f).n(Unit.INSTANCE);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(InterfaceC1349x owner) {
        Intrinsics.d(owner, "owner");
        this.f55408a = true;
        ((fl.i) this.f55409b.f694f).n(Unit.INSTANCE);
    }
}
