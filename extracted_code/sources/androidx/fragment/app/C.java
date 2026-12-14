package androidx.fragment.app;

import i.AbstractC3621h;
import i.InterfaceC3622i;
import t.InterfaceC4819a;

/* loaded from: classes3.dex */
public final class C implements InterfaceC4819a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21371a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21372b;

    public /* synthetic */ C(int i10, Object obj) {
        this.f21371a = i10;
        this.f21372b = obj;
    }

    @Override // t.InterfaceC4819a
    public final Object apply() {
        switch (this.f21371a) {
            case 0:
                I i10 = (I) this.f21372b;
                Object obj = i10.mHost;
                return obj instanceof InterfaceC3622i ? ((InterfaceC3622i) obj).getActivityResultRegistry() : i10.requireActivity().getActivityResultRegistry();
            default:
                return (AbstractC3621h) this.f21372b;
        }
    }
}
