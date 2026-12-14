package P;

import B.C0133e0;
import F.C0326c0;
import T0.AbstractC0931u0;
import T0.I0;
import T0.e1;
import d1.C2836g;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class j0 implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ A0.T f11841a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Z f11842b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i1.w f11843c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1.q f11844d;

    public j0(A0.T t9, Z z5, i1.w wVar, i1.q qVar) {
        this.f11841a = t9;
        this.f11842b = z5;
        this.f11843c = wVar;
        this.f11844d = qVar;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object obj4;
        InterfaceC4837r interfaceC4837r = (InterfaceC4837r) obj;
        ((Number) obj3).intValue();
        i1.w wVar = this.f11843c;
        long j10 = wVar.f46638b;
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(-84507373);
        boolean booleanValue = ((Boolean) c3507s.j(AbstractC0931u0.f15481w)).booleanValue();
        boolean g8 = c3507s.g(booleanValue);
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (g8 || K5 == w6) {
            K5 = new Y.f(booleanValue);
            c3507s.g0(K5);
        }
        Y.f fVar = (Y.f) K5;
        A0.T t9 = this.f11841a;
        boolean z5 = t9.f279a != 16;
        if (((Boolean) ((H0) ((I0) ((e1) c3507s.j(AbstractC0931u0.f15479t))).f15256a).getValue()).booleanValue()) {
            Z z6 = this.f11842b;
            if (z6.b() && d1.L.c(j10) && z5) {
                c3507s.W(-707487962);
                C2836g c2836g = wVar.f46637a;
                d1.L l10 = new d1.L(j10);
                boolean h6 = c3507s.h(fVar);
                Object K9 = c3507s.K();
                if (h6 || K9 == w6) {
                    K9 = new C0133e0(fVar, null, 8);
                    c3507s.g0(K9);
                }
                C3474b.g(c2836g, l10, (Function2) K9, c3507s);
                boolean h10 = c3507s.h(fVar) | c3507s.h(this.f11844d) | c3507s.f(wVar) | c3507s.h(z6) | c3507s.f(t9);
                Object K10 = c3507s.K();
                if (h10 || K10 == w6) {
                    C0326c0 c0326c0 = new C0326c0(fVar, this.f11844d, wVar, z6, t9, 1);
                    c3507s.g0(c0326c0);
                    K10 = c0326c0;
                }
                obj4 = androidx.compose.ui.draw.a.c(interfaceC4837r, (Function1) K10);
                c3507s.p(false);
                c3507s.p(false);
                return obj4;
            }
        }
        c3507s.W(-705473241);
        c3507s.p(false);
        obj4 = C4834o.f54997a;
        c3507s.p(false);
        return obj4;
    }
}
