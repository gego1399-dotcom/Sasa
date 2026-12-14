package a0;

import A0.C0070n;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import t0.InterfaceC4837r;

/* renamed from: a0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1079h implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function0 f19550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f19551b;

    public C1079h(Function0 function0, boolean z5) {
        this.f19550a = function0;
        this.f19551b = z5;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC4837r interfaceC4837r = (InterfaceC4837r) obj;
        ((Number) obj3).intValue();
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(-196777734);
        final long j10 = ((c0) c3507s.j(d0.f19535a)).f19529a;
        boolean e10 = c3507s.e(j10);
        final Function0 function0 = this.f19550a;
        boolean f6 = e10 | c3507s.f(function0);
        final boolean z5 = this.f19551b;
        boolean g8 = f6 | c3507s.g(z5);
        Object K5 = c3507s.K();
        if (g8 || K5 == C3498n.f45850a) {
            K5 = new Function1() { // from class: a0.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    x0.c cVar = (x0.c) obj4;
                    return cVar.a(new C1078g(function0, z5, Hf.c.x(cVar, Float.intBitsToFloat((int) (cVar.f57308a.d() >> 32)) / 2.0f), new C0070n(j10, 5)));
                }
            };
            c3507s.g0(K5);
        }
        InterfaceC4837r b7 = androidx.compose.ui.draw.a.b(interfaceC4837r, (Function1) K5);
        c3507s.p(false);
        return b7;
    }
}
