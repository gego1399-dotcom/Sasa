package kl;

import dl.AbstractC3026C;

/* renamed from: kl.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4068l extends AbstractC3026C {

    /* renamed from: b, reason: collision with root package name */
    public static final C4068l f50788b = new C4068l();

    @Override // dl.AbstractC3026C
    public final AbstractC3026C R(int i10) {
        il.h.a(i10);
        return i10 >= AbstractC4067k.f50785d ? this : super.R(i10);
    }

    @Override // dl.AbstractC3026C
    public final void o(Aj.k kVar, Runnable runnable) {
        C4061e.f50776c.f50778b.b(runnable, true, false);
    }

    @Override // dl.AbstractC3026C
    public final void q(Aj.k kVar, Runnable runnable) {
        C4061e.f50776c.f50778b.b(runnable, true, true);
    }

    @Override // dl.AbstractC3026C
    public final String toString() {
        return "Dispatchers.IO";
    }
}
