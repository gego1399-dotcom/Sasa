package androidx.compose.ui.layout;

import Q0.C0710p;
import Q0.RunnableC0711q;
import Q0.j0;
import Q0.s0;
import Q0.t0;
import Q0.u0;
import S0.P;
import t0.InterfaceC4837r;
import y.z;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final z f20927a;

    /* renamed from: b, reason: collision with root package name */
    public static final t0[] f20928b;

    /* renamed from: c, reason: collision with root package name */
    public static final z f20929c;

    static {
        z zVar = new z(8);
        t0.f12679a.getClass();
        u0 u0Var = s0.f12672g;
        zVar.h(1, u0Var);
        u0 u0Var2 = s0.f12671f;
        zVar.h(2, u0Var2);
        u0 u0Var3 = s0.f12667b;
        zVar.h(4, u0Var3);
        u0 u0Var4 = s0.f12669d;
        zVar.h(8, u0Var4);
        u0 u0Var5 = s0.f12673h;
        zVar.h(16, u0Var5);
        u0 u0Var6 = s0.f12670e;
        zVar.h(32, u0Var6);
        u0 u0Var7 = s0.f12674i;
        zVar.h(64, u0Var7);
        f20927a = zVar;
        f20928b = new t0[]{u0Var, u0Var2, u0Var3, u0Var7, u0Var5, u0Var6, u0Var4, s0.f12675j, s0.f12668c};
        z zVar2 = new z(7);
        zVar2.h(1, u0Var);
        zVar2.h(2, u0Var2);
        zVar2.h(4, u0Var3);
        zVar2.h(16, u0Var5);
        zVar2.h(64, u0Var7);
        zVar2.h(32, u0Var6);
        zVar2.h(8, u0Var4);
        f20929c = zVar2;
    }

    public static final void a(P p10, C0710p c0710p, long j10, int i10, int i11) {
        if (j0.g(j10, -1L)) {
            return;
        }
        p10.a(c0710p.b(), (int) ((j10 >>> 48) & 65535));
        p10.a(c0710p.d(), (int) ((j10 >>> 32) & 65535));
        p10.a(c0710p.c(), i10 - ((int) ((j10 >>> 16) & 65535)));
        p10.a(c0710p.a(), i11 - ((int) (j10 & 65535)));
    }

    public static final InterfaceC4837r b(RunnableC0711q runnableC0711q) {
        return new RulerProviderModifierElement(runnableC0711q);
    }
}
