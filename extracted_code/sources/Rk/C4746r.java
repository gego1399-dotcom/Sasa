package rk;

import Qk.AbstractC0722c;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.F;
import Qk.c0;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import bk.InterfaceC1529a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jk.C3975d;
import jk.EnumC3973b;
import jk.y;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import nk.C4449i;
import nk.I;
import zk.C5434e;

/* renamed from: rk.r, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4746r {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1529a f54678a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f54679b;

    /* renamed from: c, reason: collision with root package name */
    public final Km.f f54680c;

    /* renamed from: d, reason: collision with root package name */
    public final EnumC3973b f54681d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f54682e;

    public C4746r(InterfaceC1529a interfaceC1529a, boolean z5, Km.f containerContext, EnumC3973b enumC3973b, boolean z6) {
        Intrinsics.d(containerContext, "containerContext");
        this.f54678a = interfaceC1529a;
        this.f54679b = z5;
        this.f54680c = containerContext;
        this.f54681d = enumC3973b;
        this.f54682e = z6;
    }

    public static void a(Object obj, ArrayList arrayList, C4449i c4449i) {
        arrayList.add(obj);
        Iterable iterable = (Iterable) c4449i.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                a(it.next(), arrayList, c4449i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static C4736h b(InterfaceC1173Q interfaceC1173Q) {
        Iterable iterable;
        EnumC4735g enumC4735g;
        Intrinsics.d(interfaceC1173Q, "<this>");
        if (!(interfaceC1173Q instanceof I)) {
            return null;
        }
        List upperBounds = interfaceC1173Q.getUpperBounds();
        Intrinsics.c(upperBounds, "this.upperBounds");
        List<Tk.c> list = upperBounds;
        boolean z5 = list instanceof Collection;
        if (z5 && list.isEmpty()) {
            return null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!Rk.g.B((Tk.c) it.next())) {
                if (!z5 || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (d((Tk.c) it2.next()) != null) {
                            iterable = upperBounds;
                            break;
                        }
                    }
                }
                if (z5 && list.isEmpty()) {
                    return null;
                }
                for (Tk.c cVar : list) {
                    Intrinsics.d(cVar, "<this>");
                    if (AbstractC0722c.f((AbstractC0744z) cVar) != null) {
                        iterable = new ArrayList();
                        for (Tk.c cVar2 : list) {
                            Intrinsics.d(cVar2, "<this>");
                            AbstractC0744z f6 = AbstractC0722c.f((AbstractC0744z) cVar2);
                            if (f6 != null) {
                                iterable.add(f6);
                            }
                        }
                        Iterable iterable2 = iterable;
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (!Rk.g.H((Tk.c) it3.next())) {
                                    enumC4735g = EnumC4735g.f54656c;
                                    break;
                                }
                            }
                        }
                        enumC4735g = EnumC4735g.f54655b;
                        return new C4736h(enumC4735g, iterable != upperBounds);
                    }
                }
                return null;
            }
        }
        return null;
    }

    public static C5434e c(F f6) {
        Intrinsics.d(f6, "<this>");
        Sk.f fVar = c0.f13020a;
        InterfaceC1188g j10 = f6.x().j();
        InterfaceC1186e interfaceC1186e = j10 instanceof InterfaceC1186e ? (InterfaceC1186e) j10 : null;
        if (interfaceC1186e != null) {
            return Ck.f.g(interfaceC1186e);
        }
        return null;
    }

    public static EnumC4735g d(Tk.c cVar) {
        F h6;
        F h10;
        Intrinsics.d(cVar, "<this>");
        AbstractC0738t g8 = Rk.g.g(cVar);
        if (g8 == null || (h6 = Rk.g.N(g8)) == null) {
            h6 = Rk.g.h(cVar);
            Intrinsics.checkNotNull(h6);
        }
        if (Rk.g.F(h6)) {
            return EnumC4735g.f54655b;
        }
        AbstractC0738t g9 = Rk.g.g(cVar);
        if (g9 == null || (h10 = Rk.g.Y(g9)) == null) {
            h10 = Rk.g.h(cVar);
            Intrinsics.checkNotNull(h10);
        }
        if (Rk.g.F(h10)) {
            return null;
        }
        return EnumC4735g.f54656c;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, kotlin.Lazy] */
    public final ArrayList e(Tk.c cVar) {
        Km.f fVar = this.f54680c;
        y yVar = (y) fVar.f9363e.getValue();
        C3975d c3975d = ((C4327a) fVar.f9360b).f52095q;
        Intrinsics.d(cVar, "<this>");
        C4729a c4729a = new C4729a(cVar, c3975d.b(yVar, ((AbstractC0744z) cVar).getAnnotations()), null);
        C4449i c4449i = new C4449i(2, this);
        ArrayList arrayList = new ArrayList(1);
        a(c4729a, arrayList, c4449i);
        return arrayList;
    }
}
