package F;

import D.C0229b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: F.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0339j implements O {

    /* renamed from: a, reason: collision with root package name */
    public final J f4687a;

    /* renamed from: b, reason: collision with root package name */
    public final C0337i f4688b = new C0337i(0, this);

    /* renamed from: c, reason: collision with root package name */
    public final D.j0 f4689c = new D.j0();

    public C0339j(J j10) {
        this.f4687a = j10;
    }

    @Override // F.O
    public final Object a(A.F f6, H h6) {
        D.f0 f0Var = D.f0.f2907a;
        Object k10 = dl.J.k(new C0229b(this, f6, (Continuation) null), h6);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }
}
