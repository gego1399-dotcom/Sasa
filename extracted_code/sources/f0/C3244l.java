package f0;

import D.f0;
import F.C0337i;
import F.O;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: f0.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3244l implements O {

    /* renamed from: a, reason: collision with root package name */
    public final C0337i f44356a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3245m f44357b;

    public C3244l(C3245m c3245m) {
        this.f44357b = c3245m;
        this.f44356a = new C0337i(1, c3245m);
    }

    @Override // F.O
    public final Object a(A.F f6, F.H h6) {
        Object a2 = this.f44357b.a(f0.f2908b, new C3243k(this, f6, (Continuation) null), h6);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }
}
