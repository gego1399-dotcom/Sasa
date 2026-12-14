package androidx.compose.foundation;

import B5.T;
import D.C0249w;
import D.X;
import D.b0;
import G.j;
import T0.G0;
import h0.C;
import t0.AbstractC4820a;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final C f20697a = new C(new T(24));

    public static final InterfaceC4837r a(j jVar, X x10) {
        C4834o c4834o = C4834o.f54997a;
        return x10 == null ? c4834o : x10 instanceof b0 ? new IndicationModifierElement(jVar, (b0) x10) : AbstractC4820a.a(c4834o, G0.f15252a, new C0249w(1, x10, jVar));
    }
}
