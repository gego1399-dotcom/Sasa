package androidx.compose.foundation;

import A0.Q;
import D.AbstractC0252z;
import D.C0240m;
import D.C0249w;
import D.O;
import D.X;
import D.b0;
import F.C0343l;
import F.EnumC0338i0;
import F.z0;
import G.j;
import T0.G0;
import a1.C1108h;
import android.view.KeyEvent;
import kotlin.jvm.functions.Function0;
import q1.AbstractC4629a;
import t0.AbstractC4820a;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class a {
    public static final InterfaceC4837r a(InterfaceC4837r interfaceC4837r, long j10, Q q5) {
        return interfaceC4837r.d(new BackgroundElement(j10, q5, G0.f15252a));
    }

    public static final InterfaceC4837r b(InterfaceC4837r interfaceC4837r, j jVar, X x10, boolean z5, C1108h c1108h, Function0 function0) {
        InterfaceC4837r a2;
        if (x10 instanceof b0) {
            a2 = new ClickableElement(jVar, (b0) x10, false, z5, null, c1108h, function0);
        } else if (x10 == null) {
            a2 = new ClickableElement(jVar, null, false, z5, null, c1108h, function0);
        } else if (jVar != null) {
            a2 = c.a(jVar, x10).d(new ClickableElement(jVar, null, false, z5, null, c1108h, function0));
        } else {
            b bVar = new b(x10, z5, c1108h, function0);
            a2 = AbstractC4820a.a(C4834o.f54997a, G0.f15252a, bVar);
        }
        return interfaceC4837r.d(a2);
    }

    public static /* synthetic */ InterfaceC4837r c(InterfaceC4837r interfaceC4837r, j jVar, X x10, boolean z5, C1108h c1108h, Function0 function0, int i10) {
        if ((i10 & 4) != 0) {
            z5 = true;
        }
        boolean z6 = z5;
        if ((i10 & 16) != 0) {
            c1108h = null;
        }
        return b(interfaceC4837r, jVar, x10, z6, c1108h, function0);
    }

    public static /* synthetic */ InterfaceC4837r d(InterfaceC4837r interfaceC4837r, C1108h c1108h, Function0 function0, int i10) {
        if ((i10 & 4) != 0) {
            c1108h = null;
        }
        return AbstractC4820a.a(interfaceC4837r, G0.f15252a, new C0249w(0, c1108h, function0));
    }

    public static InterfaceC4837r e(InterfaceC4837r interfaceC4837r, String str, C1108h c1108h, Function0 function0, int i10) {
        return interfaceC4837r.d(new ClickableElement(null, null, true, true, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : c1108h, function0));
    }

    public static InterfaceC4837r f(InterfaceC4837r interfaceC4837r, j jVar, Function0 function0) {
        return interfaceC4837r.d(new CombinedClickableElement(jVar, function0));
    }

    public static final InterfaceC4837r g(InterfaceC4837r interfaceC4837r, boolean z5, j jVar) {
        return interfaceC4837r.d(z5 ? new FocusableElement(jVar) : C4834o.f54997a);
    }

    public static InterfaceC4837r h(InterfaceC4837r interfaceC4837r, j jVar) {
        return interfaceC4837r.d(new HoverableElement(jVar));
    }

    public static final boolean i(KeyEvent keyEvent) {
        long E10 = K0.c.E(keyEvent);
        int i10 = K0.a.f8781p;
        return K0.a.a(E10, K0.a.f8775h) || K0.a.a(E10, K0.a.f8778k) || K0.a.a(E10, K0.a.f8780o) || K0.a.a(E10, K0.a.f8777j);
    }

    public static InterfaceC4837r j(InterfaceC4837r interfaceC4837r, z0 z0Var, EnumC0338i0 enumC0338i0, boolean z5, C0343l c0343l, j jVar, boolean z6, C0240m c0240m) {
        float f6 = AbstractC0252z.f3046a;
        EnumC0338i0 enumC0338i02 = EnumC0338i0.f4684a;
        C4834o c4834o = C4834o.f54997a;
        return interfaceC4837r.d(enumC0338i0 == enumC0338i02 ? AbstractC4629a.b(c4834o, O.f2849c) : AbstractC4629a.b(c4834o, O.f2848b)).d(new ScrollingContainerElement(c0240m, c0343l, enumC0338i0, z0Var, jVar, z5, z6));
    }
}
