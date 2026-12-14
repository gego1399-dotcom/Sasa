package w9;

import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import gl.C3434V;
import gl.C3460v;
import gl.a0;
import gl.l0;
import kotlin.jvm.internal.Intrinsics;
import z9.C5405b;
import z9.C5407d;
import z9.InterfaceC5404a;
import z9.InterfaceC5406c;

/* renamed from: w9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5092c extends f0 {

    /* renamed from: A, reason: collision with root package name */
    public final C3434V f56951A;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC5406c f56952y;

    /* renamed from: z, reason: collision with root package name */
    public final l0 f56953z;

    public C5092c(InterfaceC5406c challengeRepository, InterfaceC5404a interfaceC5404a, G9.b bVar) {
        Intrinsics.d(challengeRepository, "challengeRepository");
        this.f56952y = challengeRepository;
        l0 c2 = a0.c(new G9.c((String) ((C5405b) interfaceC5404a).f59066b.f45566a.getValue(), G9.d.f5692a, bVar));
        this.f56953z = c2;
        this.f56951A = new C3434V(c2);
        a0.r(new C3460v(a0.j(new O7.f(((C5407d) challengeRepository).f59072b, 3)), new S7.f(this, null, 19), 2), g0.e(this));
    }

    public final void x() {
        l0 l0Var;
        Object value;
        Object value2;
        do {
            l0Var = this.f56953z;
            value = l0Var.getValue();
        } while (!l0Var.h(value, G9.c.a((G9.c) value, G9.d.f5692a)));
        C5407d c5407d = (C5407d) this.f56952y;
        c5407d.b(null);
        l0 l0Var2 = c5407d.f59073c;
        do {
            value2 = l0Var2.getValue();
        } while (!l0Var2.h(value2, null));
    }
}
