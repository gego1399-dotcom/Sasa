package Yj;

import Qk.AbstractC0721b;
import Qk.C;
import Qk.M;
import Qk.V;
import Xj.n;
import ak.AbstractC1204w;
import ak.C1171O;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import ak.InterfaceC1206y;
import dk.AbstractC3003C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.o;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class b extends AbstractC0721b {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c f18947c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar) {
        super(cVar.f18949e);
        this.f18947c = cVar;
    }

    @Override // Qk.AbstractC0729j
    public final Collection a() {
        List h6;
        int collectionSizeOrDefault;
        int collectionSizeOrDefault2;
        c cVar = this.f18947c;
        int i10 = cVar.f18952h;
        int ordinal = cVar.f18951g.ordinal();
        if (ordinal == 0) {
            h6 = o.h(c.f18948l);
        } else if (ordinal == 1) {
            h6 = o.h(c.f18948l);
        } else if (ordinal == 2) {
            h6 = CollectionsKt.listOf(c.m, new C5431b(n.f18484j, e.f18959d.a(i10)));
        } else {
            if (ordinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            h6 = CollectionsKt.listOf(c.m, new C5431b(n.f18479e, e.f18960e.a(i10)));
        }
        InterfaceC1206y j10 = ((AbstractC3003C) cVar.f18950f).j();
        List<C5431b> list = h6;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        for (C5431b c5431b : list) {
            InterfaceC1186e d7 = AbstractC1204w.d(j10, c5431b);
            if (d7 == null) {
                throw new IllegalStateException(("Built-in class " + c5431b + " not found").toString());
            }
            List A02 = CollectionsKt.A0(d7.v().getParameters().size(), cVar.f18955k);
            collectionSizeOrDefault2 = CollectionsKt__IterablesKt.collectionSizeOrDefault(A02, 10);
            ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault2);
            Iterator it = A02.iterator();
            while (it.hasNext()) {
                arrayList2.add(new V(((InterfaceC1173Q) it.next()).m()));
            }
            M.f12994b.getClass();
            arrayList.add(C.b(M.f12995c, d7, arrayList2));
        }
        return CollectionsKt.G0(arrayList);
    }

    @Override // Qk.AbstractC0729j
    public final C1171O d() {
        return C1171O.f20016c;
    }

    @Override // Qk.Q
    public final List getParameters() {
        return this.f18947c.f18955k;
    }

    @Override // Qk.AbstractC0721b, Qk.Q
    public final InterfaceC1188g j() {
        return this.f18947c;
    }

    @Override // Qk.Q
    public final boolean l() {
        return true;
    }

    @Override // Qk.AbstractC0721b
    /* renamed from: n */
    public final InterfaceC1186e j() {
        return this.f18947c;
    }

    public final String toString() {
        return this.f18947c.toString();
    }
}
