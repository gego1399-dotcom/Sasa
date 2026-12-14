package i0;

import B.a1;
import com.google.android.recaptcha.internal.I7;
import h0.A0;
import h0.InterfaceC3476c;
import p0.C4558c;

/* renamed from: i0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3631f extends J {

    /* renamed from: d, reason: collision with root package name */
    public static final C3631f f46545d = new C3631f(0, 2, 1);

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        C4558c c4558c = (C4558c) hVar.i(1);
        int i10 = c4558c != null ? c4558c.f53782a : 0;
        C3626a c3626a = (C3626a) hVar.i(0);
        if (i10 > 0) {
            interfaceC3476c = new a1(interfaceC3476c, i10);
        }
        c3626a.R(interfaceC3476c, a02, iVar, k10 != null ? new I7(k10, a02) : null);
    }
}
