package ci;

import android.content.Context;
import java.util.Objects;

/* renamed from: ci.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1634l extends io.flutter.plugin.platform.i {

    /* renamed from: a, reason: collision with root package name */
    public final Sh.f f23973a;

    /* renamed from: b, reason: collision with root package name */
    public final B5.K f23974b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1634l(Sh.f fVar, Context context, B5.K k10) {
        super(C1655w.a());
        InterfaceC1656x.f24066l0.getClass();
        this.f23973a = fVar;
        this.f23974b = k10;
        new C1636m(context, fVar);
    }

    @Override // io.flutter.plugin.platform.i
    public final io.flutter.plugin.platform.h create(Context context, int i10, Object obj) {
        w0 w0Var = (w0) obj;
        Objects.requireNonNull(w0Var);
        Y.k kVar = new Y.k();
        C1652u0 j10 = w0Var.j();
        AbstractC1626h.i(j10, kVar);
        kVar.b(AbstractC1626h.a(w0Var.a()));
        kVar.d(w0Var.c());
        kVar.j(w0Var.f());
        kVar.k(w0Var.g());
        kVar.l(w0Var.h());
        kVar.c(w0Var.b());
        kVar.i(w0Var.e());
        kVar.m(w0Var.i());
        kVar.e(w0Var.d());
        String a2 = j10.a();
        if (a2 != null && !a2.isEmpty()) {
            kVar.n(a2);
        }
        return kVar.a(i10, context, this.f23973a, this.f23974b, j10.b());
    }
}
