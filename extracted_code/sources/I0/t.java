package i0;

import com.google.android.recaptcha.internal.I7;
import h0.A0;
import h0.AbstractC3508t;
import h0.C3472a;
import h0.InterfaceC3476c;
import h0.x0;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class t extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final t f46563d = new t(0, 3, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        I7 i72;
        x0 x0Var = (x0) hVar.i(1);
        C3472a c3472a = (C3472a) hVar.i(0);
        C3628c c3628c = (C3628c) hVar.i(2);
        A0 s6 = x0Var.s();
        if (k10 != null) {
            try {
                i72 = new I7(k10, a02);
            } catch (Throwable th2) {
                s6.e(false);
                throw th2;
            }
        } else {
            i72 = null;
        }
        if (!c3628c.f46542b.T()) {
            AbstractC3508t.c("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
        }
        c3628c.f46541a.S(interfaceC3476c, s6, iVar, i72);
        Unit unit = Unit.INSTANCE;
        s6.e(true);
        a02.d();
        c3472a.getClass();
        a02.z(x0Var, x0Var.f(c3472a));
        a02.k();
    }
}
