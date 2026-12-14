package Wk;

import Qk.AbstractC0744z;
import Qk.K;
import Qk.M;
import Qk.c0;
import ak.AbstractC1204w;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import dk.S;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n implements InterfaceC1044e {

    /* renamed from: b, reason: collision with root package name */
    public static final n f18062b = new n(0);

    /* renamed from: c, reason: collision with root package name */
    public static final n f18063c = new n(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18064a;

    public /* synthetic */ n(int i10) {
        this.f18064a = i10;
    }

    @Override // Wk.InterfaceC1044e
    public final String a(lk.e eVar) {
        switch (this.f18064a) {
        }
        return im.c.B(this, eVar);
    }

    @Override // Wk.InterfaceC1044e
    public final boolean b(lk.e eVar) {
        Qk.F b7;
        switch (this.f18064a) {
            case 0:
                S secondParameter = (S) eVar.o0().get(1);
                V2.f fVar = Xj.l.f18420d;
                Intrinsics.c(secondParameter, "secondParameter");
                InterfaceC1206y j10 = Gk.e.j(secondParameter);
                fVar.getClass();
                InterfaceC1186e d7 = AbstractC1204w.d(j10, Xj.m.f18441Q);
                if (d7 == null) {
                    b7 = null;
                } else {
                    M.f12994b.getClass();
                    M m = M.f12995c;
                    List parameters = d7.v().getParameters();
                    Intrinsics.c(parameters, "kPropertyClass.typeConstructor.parameters");
                    Object r02 = CollectionsKt.r0(parameters);
                    Intrinsics.c(r02, "kPropertyClass.typeConstructor.parameters.single()");
                    b7 = Qk.C.b(m, d7, kotlin.collections.o.h(new K((InterfaceC1173Q) r02)));
                }
                if (b7 == null) {
                    return false;
                }
                AbstractC0744z type = secondParameter.getType();
                Intrinsics.c(type, "secondParameter.type");
                return Rk.d.f14586a.b(b7, c0.h(type, false));
            default:
                List o02 = eVar.o0();
                Intrinsics.c(o02, "functionDescriptor.valueParameters");
                List<S> list = o02;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (S it : list) {
                        Intrinsics.c(it, "it");
                        if (Gk.e.a(it) || it.f42815j != null) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // Wk.InterfaceC1044e
    public final String getDescription() {
        switch (this.f18064a) {
            case 0:
                return "second parameter must be of type KProperty<*> or its supertype";
            default:
                return "should not have varargs or parameters with default values";
        }
    }
}
