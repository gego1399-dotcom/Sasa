package ok;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.M;
import Qk.Q;
import Qk.U;
import Qk.V;
import Qk.X;
import Xj.h;
import Y.i;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;
import nf.C4430a;
import nk.C4449i;

/* renamed from: ok.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4539d extends X {

    /* renamed from: c, reason: collision with root package name */
    public static final C4536a f53598c = com.bumptech.glide.c.M(2, false, null, 5).b(3);

    /* renamed from: d, reason: collision with root package name */
    public static final C4536a f53599d = com.bumptech.glide.c.M(2, false, null, 5).b(2);

    /* renamed from: b, reason: collision with root package name */
    public final i f53600b = new i(new C4430a(6));

    @Override // Qk.X
    public final U d(AbstractC0744z abstractC0744z) {
        return new V(h(abstractC0744z, new C4536a(2, false, false, null, 62)));
    }

    public final Pair g(F f6, InterfaceC1186e interfaceC1186e, C4536a c4536a) {
        int collectionSizeOrDefault;
        if (f6.x().getParameters().isEmpty()) {
            return new Pair(f6, Boolean.FALSE);
        }
        if (h.x(f6)) {
            U u = (U) f6.t().get(0);
            int a2 = u.a();
            AbstractC0744z b7 = u.b();
            Intrinsics.c(b7, "componentTypeProjection.type");
            return new Pair(C.c(f6.w(), f6.x(), o.h(new V(a2, h(b7, c4536a))), f6.y()), Boolean.FALSE);
        }
        if (AbstractC0722c.j(f6)) {
            return new Pair(Sk.i.c(Sk.h.ERROR_RAW_TYPE, f6.x().toString()), Boolean.FALSE);
        }
        Jk.o V0 = interfaceC1186e.V0(this);
        Intrinsics.c(V0, "declaration.getMemberScope(this)");
        M w6 = f6.w();
        Q v10 = interfaceC1186e.v();
        Intrinsics.c(v10, "declaration.typeConstructor");
        List parameters = interfaceC1186e.v().getParameters();
        Intrinsics.c(parameters, "declaration.typeConstructor.parameters");
        List<InterfaceC1173Q> list = parameters;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (InterfaceC1173Q parameter : list) {
            Intrinsics.c(parameter, "parameter");
            i iVar = this.f53600b;
            arrayList.add(C4430a.e(parameter, c4536a, iVar, iVar.I0(parameter, c4536a)));
        }
        return new Pair(C.e(w6, v10, arrayList, f6.y(), V0, new C4449i(interfaceC1186e, this, f6, c4536a)), Boolean.TRUE);
    }

    public final AbstractC0744z h(AbstractC0744z abstractC0744z, C4536a c4536a) {
        InterfaceC1188g j10 = abstractC0744z.x().j();
        if (j10 instanceof InterfaceC1173Q) {
            c4536a.getClass();
            return h(this.f53600b.I0((InterfaceC1173Q) j10, C4536a.a(c4536a, 0, true, null, null, 59)), c4536a);
        }
        if (!(j10 instanceof InterfaceC1186e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + j10).toString());
        }
        InterfaceC1188g j11 = AbstractC0722c.z(abstractC0744z).x().j();
        if (j11 instanceof InterfaceC1186e) {
            Pair g8 = g(AbstractC0722c.l(abstractC0744z), (InterfaceC1186e) j10, f53598c);
            F f6 = (F) g8.f50799a;
            boolean booleanValue = ((Boolean) g8.f50800b).booleanValue();
            Pair g9 = g(AbstractC0722c.z(abstractC0744z), (InterfaceC1186e) j11, f53599d);
            F f10 = (F) g9.f50799a;
            return (booleanValue || ((Boolean) g9.f50800b).booleanValue()) ? new C4541f(f6, f10) : C.a(f6, f10);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + j11 + "\" while for lower it's \"" + j10 + '\"').toString());
    }
}
