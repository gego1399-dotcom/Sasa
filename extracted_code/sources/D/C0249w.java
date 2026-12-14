package D;

import B.C0128c;
import B.C0150n;
import a0.AbstractC1052F;
import a0.C1051E;
import a1.C1108h;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.C4834o;
import t0.InterfaceC4837r;
import z0.C5364b;

/* renamed from: D.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0249w implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3018a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f3019b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f3020c;

    public /* synthetic */ C0249w(int i10, Object obj, Object obj2) {
        this.f3018a = i10;
        this.f3019b = obj;
        this.f3020c = obj2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        G.j jVar;
        switch (this.f3018a) {
            case 0:
                ((Number) obj3).intValue();
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
                c3507s.W(-756081143);
                X x10 = (X) c3507s.j(androidx.compose.foundation.c.f20697a);
                if (x10 instanceof b0) {
                    c3507s.W(-1604682242);
                    c3507s.p(false);
                    jVar = null;
                } else {
                    c3507s.W(-1604549624);
                    Object K5 = c3507s.K();
                    if (K5 == C3498n.f45850a) {
                        K5 = new G.j();
                        c3507s.g0(K5);
                    }
                    jVar = (G.j) K5;
                    c3507s.p(false);
                }
                InterfaceC4837r b7 = androidx.compose.foundation.a.b(C4834o.f54997a, jVar, x10, true, (C1108h) this.f3019b, (Function0) this.f3020c);
                c3507s.p(false);
                return b7;
            case 1:
                ((Number) obj3).intValue();
                C3507s c3507s2 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s2.W(-353972293);
                Y a2 = ((X) this.f3019b).a((G.j) this.f3020c, c3507s2);
                boolean f6 = c3507s2.f(a2);
                Object K9 = c3507s2.K();
                if (f6 || K9 == C3498n.f45850a) {
                    K9 = new Z(a2);
                    c3507s2.g0(K9);
                }
                Z z5 = (Z) K9;
                c3507s2.p(false);
                return z5;
            case 2:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Number) obj3).intValue();
                C3507s c3507s3 = (C3507s) interfaceC3500o;
                if (c3507s3.N(intValue & 1, (intValue & 17) != 16)) {
                    Object K10 = c3507s3.K();
                    if (K10 == C3498n.f45850a) {
                        K10 = new E.e();
                        c3507s3.g0(K10);
                    }
                    E.e eVar = (E.e) K10;
                    Function1 function1 = (Function1) this.f3019b;
                    E.c cVar = (E.c) this.f3020c;
                    eVar.f3608a.clear();
                    function1.invoke(eVar);
                    eVar.a(cVar, c3507s3, 0);
                } else {
                    c3507s3.Q();
                }
                return Unit.INSTANCE;
            case 3:
                ((Number) obj3).intValue();
                G.j jVar2 = (G.j) this.f3020c;
                C3507s c3507s4 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s4.W(-102778667);
                Object K11 = c3507s4.K();
                h0.W w6 = C3498n.f45850a;
                if (K11 == w6) {
                    K11 = C3474b.k(c3507s4);
                    c3507s4.g0(K11);
                }
                dl.G g8 = (dl.G) K11;
                Object K12 = c3507s4.K();
                if (K12 == w6) {
                    K12 = androidx.compose.runtime.d.j(null);
                    c3507s4.g0(K12);
                }
                InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K12;
                InterfaceC3475b0 l10 = androidx.compose.runtime.d.l((Function1) this.f3019b, c3507s4);
                boolean f10 = c3507s4.f(jVar2);
                Object K13 = c3507s4.K();
                if (f10 || K13 == w6) {
                    K13 = new B.M(23, interfaceC3475b0, jVar2);
                    c3507s4.g0(K13);
                }
                C3474b.d(jVar2, (Function1) K13, c3507s4);
                boolean h6 = c3507s4.h(g8) | c3507s4.f(jVar2) | c3507s4.f(l10);
                Object K14 = c3507s4.K();
                if (h6 || K14 == w6) {
                    K14 = new P.s0(g8, interfaceC3475b0, jVar2, l10);
                    c3507s4.g0(K14);
                }
                InterfaceC4837r a10 = M0.J.a(C4834o.f54997a, jVar2, (PointerInputEventHandler) K14);
                c3507s4.p(false);
                return a10;
            default:
                ((Number) obj3).intValue();
                C3507s c3507s5 = (C3507s) ((InterfaceC3500o) obj2);
                c3507s5.W(759876635);
                Function0 function0 = (Function0) this.f3020c;
                Object K15 = c3507s5.K();
                h0.W w10 = C3498n.f45850a;
                if (K15 == w10) {
                    K15 = androidx.compose.runtime.d.e(function0);
                    c3507s5.g0(K15);
                }
                O0 o02 = (O0) K15;
                Object K16 = c3507s5.K();
                if (K16 == w10) {
                    K16 = new C0128c(new C5364b(((C5364b) o02.getValue()).f58658a), AbstractC1052F.f19435b, new C5364b(AbstractC1052F.f19436c), 8);
                    c3507s5.g0(K16);
                }
                C0128c c0128c = (C0128c) K16;
                Unit unit = Unit.INSTANCE;
                boolean h10 = c3507s5.h(c0128c);
                Object K17 = c3507s5.K();
                if (h10 || K17 == w10) {
                    K17 = new A.F(o02, c0128c, (Continuation) null, 18);
                    c3507s5.g0(K17);
                }
                C3474b.f(c3507s5, unit, (Function2) K17);
                C0150n c0150n = c0128c.f1134c;
                Function1 function12 = (Function1) this.f3019b;
                boolean f11 = c3507s5.f(c0150n);
                Object K18 = c3507s5.K();
                if (f11 || K18 == w10) {
                    K18 = new C1051E(c0150n, 0);
                    c3507s5.g0(K18);
                }
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) function12.invoke((Function0) K18);
                c3507s5.p(false);
                return interfaceC4837r;
        }
    }

    public C0249w(Function0 function0, Function1 function1) {
        this.f3018a = 4;
        this.f3020c = function0;
        this.f3019b = function1;
    }
}
