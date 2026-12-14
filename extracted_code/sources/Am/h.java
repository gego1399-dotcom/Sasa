package am;

import A0.C0064h;
import B.C0134f;
import G0.AbstractC0393b;
import G0.C0397f;
import T0.AbstractC0931u0;
import a0.C1053G;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import androidx.compose.ui.graphics.vector.VectorPainter;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.P0;
import h0.W;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.InterfaceC4633e;

/* loaded from: classes4.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final Lazy f20136a = LazyKt.lazy(new C1053G(8));

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f20137b = LazyKt.lazy(new C1053G(9));

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f20138c = LazyKt.lazy(new C1053G(10));

    /* renamed from: d, reason: collision with root package name */
    public static final Ve.a f20139d = new Ve.a(12);

    public static final F0.a a(C1213b resource, InterfaceC3500o interfaceC3500o, int i10) {
        n nVar;
        t tVar;
        Intrinsics.d(resource, "resource");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(-1508925367);
        P0 p02 = q.f20150b;
        ((o) c3507s.j(p02)).getClass();
        n a2 = o.a(c3507s);
        c3507s.W(-1389301971);
        int i11 = (i10 & 14) ^ 6;
        boolean f6 = ((i11 > 4 && c3507s.f(resource)) || (i10 & 6) == 4) | c3507s.f(a2);
        Object K5 = c3507s.K();
        W w6 = C3498n.f45850a;
        if (f6 || K5 == w6) {
            K5 = q.a(resource, a2).f20152b;
            c3507s.g0(K5);
        }
        String str = (String) K5;
        c3507s.p(false);
        boolean z5 = true;
        Continuation continuation = null;
        if (kotlin.text.p.d1(str, ".xml", true)) {
            c3507s.W(-118556854);
            c3507s.W(-1394399862);
            t C9 = Hf.c.C(s.f20156b, c3507s);
            InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
            c3507s.W(1002154924);
            Object K9 = c3507s.K();
            if (K9 == w6) {
                K9 = new C1053G(12);
                c3507s.g0(K9);
            }
            Function0 function0 = (Function0) K9;
            c3507s.p(false);
            c3507s.W(1002155875);
            if ((i11 <= 4 || !c3507s.f(resource)) && (i10 & 6) != 4) {
                z5 = false;
            }
            boolean h6 = c3507s.h(C9) | z5 | c3507s.f(interfaceC4633e);
            Object K10 = c3507s.K();
            if (h6 || K10 == w6) {
                g gVar = new g(resource, C9, interfaceC4633e, continuation, 1);
                C9 = C9;
                interfaceC4633e = interfaceC4633e;
                c3507s.g0(gVar);
                K10 = gVar;
            }
            c3507s.p(false);
            C0397f c0397f = (C0397f) K0.c.M(resource, C9, interfaceC4633e, function0, (Function2) K10, c3507s).getValue();
            c3507s.p(false);
            VectorPainter b7 = AbstractC0393b.b(c0397f, c3507s);
            c3507s.p(false);
            c3507s.p(false);
            return b7;
        }
        if (kotlin.text.p.d1(str, ".svg", true)) {
            c3507s.W(-118445595);
            c3507s.W(1371694195);
            t C10 = Hf.c.C(s.f20156b, c3507s);
            InterfaceC4633e interfaceC4633e2 = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
            c3507s.W(-946505599);
            Object K11 = c3507s.K();
            if (K11 == w6) {
                K11 = new C1053G(11);
                c3507s.g0(K11);
            }
            Function0 function02 = (Function0) K11;
            c3507s.p(false);
            c3507s.W(-946504685);
            if ((i11 <= 4 || !c3507s.f(resource)) && (i10 & 6) != 4) {
                z5 = false;
            }
            boolean h10 = c3507s.h(C10) | z5 | c3507s.f(interfaceC4633e2);
            Object K12 = c3507s.K();
            if (h10 || K12 == w6) {
                g gVar2 = new g(resource, C10, interfaceC4633e2, continuation, 0);
                C10 = C10;
                interfaceC4633e2 = interfaceC4633e2;
                c3507s.g0(gVar2);
                K12 = gVar2;
            }
            c3507s.p(false);
            F0.a aVar = (F0.a) K0.c.M(resource, C10, interfaceC4633e2, function02, (Function2) K12, c3507s).getValue();
            c3507s.p(false);
            c3507s.p(false);
            c3507s.p(false);
            return aVar;
        }
        c3507s.W(-118396429);
        c3507s.W(1838739546);
        t C11 = Hf.c.C(s.f20156b, c3507s);
        c3507s.W(707674437);
        ((o) c3507s.j(p02)).getClass();
        n a10 = o.a(c3507s);
        c3507s.p(false);
        c3507s.W(1334347382);
        Object K13 = c3507s.K();
        if (K13 == w6) {
            K13 = new C1053G(7);
            c3507s.g0(K13);
        }
        Function0 function03 = (Function0) K13;
        c3507s.p(false);
        c3507s.W(1334348812);
        if ((i11 <= 4 || !c3507s.f(resource)) && (i10 & 6) != 4) {
            z5 = false;
        }
        boolean f10 = c3507s.f(a10) | z5 | c3507s.h(C11);
        Object K14 = c3507s.K();
        if (f10 || K14 == w6) {
            nVar = a10;
            C0134f c0134f = new C0134f(resource, nVar, C11, continuation, 9);
            tVar = C11;
            c3507s.g0(c0134f);
            K14 = c0134f;
        } else {
            nVar = a10;
            tVar = C11;
        }
        c3507s.p(false);
        C0064h c0064h = (C0064h) K0.c.M(resource, tVar, nVar, function03, (Function2) K14, c3507s).getValue();
        c3507s.p(false);
        BitmapPainter bitmapPainter = new BitmapPainter(c0064h);
        c3507s.p(false);
        c3507s.p(false);
        return bitmapPainter;
    }
}
