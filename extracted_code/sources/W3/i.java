package W3;

import V3.C0983m;
import V3.C0985o;
import V3.O;
import V3.X;
import V3.Y;
import androidx.lifecycle.EnumC1343q;
import gl.C3434V;
import gl.l0;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.G;
import kotlin.jvm.internal.Intrinsics;

@X("composable")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LW3/i;", "LV3/Y;", "LW3/h;", "<init>", "()V", "navigation-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class i extends Y {

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC3475b0 f17479c = androidx.compose.runtime.d.j(Boolean.FALSE);

    @Override // V3.Y
    public final V3.E a() {
        return new h(this, AbstractC1037c.f17475a);
    }

    @Override // V3.Y
    public final void d(List list, O o3) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0983m backStackEntry = (C0983m) it.next();
            C0985o b7 = b();
            C3434V c3434v = b7.f16686e;
            Intrinsics.d(backStackEntry, "backStackEntry");
            l0 l0Var = b7.f16684c;
            Iterable iterable = (Iterable) l0Var.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (((C0983m) it2.next()) == backStackEntry) {
                        Iterable iterable2 = (Iterable) c3434v.f45566a.getValue();
                        if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            Iterator it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (((C0983m) it3.next()) == backStackEntry) {
                                    break;
                                }
                            }
                        }
                    }
                }
            }
            C0983m c0983m = (C0983m) CollectionsKt.W((List) c3434v.f45566a.getValue());
            if (c0983m != null) {
                l0Var.j(null, G.r((Set) l0Var.getValue(), c0983m));
            }
            l0Var.j(null, G.r((Set) l0Var.getValue(), backStackEntry));
            b7.f(backStackEntry);
        }
        ((H0) this.f17479c).setValue(Boolean.FALSE);
    }

    @Override // V3.Y
    public final void e(C0983m c0983m, boolean z5) {
        b().e(c0983m, z5);
        ((H0) this.f17479c).setValue(Boolean.TRUE);
    }

    public final void g(C0983m entry) {
        C0985o b7 = b();
        Intrinsics.d(entry, "entry");
        l0 l0Var = b7.f16684c;
        l0Var.j(null, G.r((Set) l0Var.getValue(), entry));
        if (!b7.f16689h.f16718g.contains(entry)) {
            throw new IllegalStateException("Cannot transition entry that is not in the back stack");
        }
        entry.b(EnumC1343q.f21743d);
    }
}
