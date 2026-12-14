package P;

import I.AbstractC0461d;
import T0.G0;
import a0.InterfaceC1083l;
import a1.AbstractC1115o;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: P.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0659e {

    /* renamed from: a, reason: collision with root package name */
    public static final float f11789a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f11790b;

    static {
        float f6 = 25;
        f11789a = f6;
        f11790b = (f6 * 2.0f) / 2.4142137f;
    }

    public static final void a(InterfaceC1083l interfaceC1083l, InterfaceC4837r interfaceC4837r, long j10, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1776202187);
        int i12 = (c3507s.f(interfaceC1083l) ? 4 : 2) | i10 | (c3507s.f(interfaceC4837r) ? 32 : 16) | 128;
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            c3507s.S();
            if ((i10 & 1) == 0 || c3507s.x()) {
                i11 = i12 & (-897);
                j10 = 9205357640488583168L;
            } else {
                c3507s.Q();
                i11 = i12 & (-897);
            }
            c3507s.q();
            int i13 = i11 & 14;
            boolean z5 = i13 == 4;
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new B9.e(19, interfaceC1083l);
                c3507s.g0(K5);
            }
            Hf.c.b(interfaceC1083l, C4822c.f54972b, p0.h.d(-1653527038, new C0653b(j10, AbstractC1115o.a(interfaceC4837r, false, (Function1) K5)), c3507s), c3507s, i13 | 432);
        } else {
            c3507s.Q();
        }
        long j11 = j10;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0651a(interfaceC1083l, interfaceC4837r, j11, i10);
        }
    }

    public static final void b(InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(694251107);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        }
        if (c3507s.N(i12 & 1, (i12 & 3) != 2)) {
            if (i13 != 0) {
                interfaceC4837r = C4834o.f54997a;
            }
            AbstractC0461d.a(c3507s, AbstractC4820a.a(androidx.compose.foundation.layout.c.h(interfaceC4837r, f11790b, f11789a), G0.f15252a, C0657d.f11786a));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.g(interfaceC4837r, i10, i11);
        }
    }
}
