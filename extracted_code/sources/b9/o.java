package B9;

import rh.InterfaceC4723b;

/* loaded from: classes3.dex */
public final class o implements InterfaceC4723b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1747a;

    /* renamed from: b, reason: collision with root package name */
    public final Tc.e f1748b;

    public /* synthetic */ o(Tc.e eVar, int i10) {
        this.f1747a = i10;
        this.f1748b = eVar;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f1747a) {
            case 0:
                this.f1748b.getClass();
                return new P9.m(1);
            case 1:
                this.f1748b.getClass();
                return new V9.c();
            case 2:
                this.f1748b.getClass();
                return new V9.h();
            default:
                this.f1748b.getClass();
                return new P9.m(2);
        }
    }
}
